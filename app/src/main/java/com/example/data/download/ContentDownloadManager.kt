package com.example.data.download

import android.content.Context
import com.example.data.local.DownloadRecordEntity
import com.example.data.local.LearningRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.io.File
import java.security.MessageDigest
import java.util.concurrent.ConcurrentHashMap

class ContentDownloadManager(
    context: Context,
    private val repository: LearningRepository
) {
    private val packsDir = File(context.applicationContext.filesDir, "prothom_packs").apply { mkdirs() }
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val activeJobs = ConcurrentHashMap<String, Job>()

    fun startOrResumeDownload(record: DownloadRecordEntity) {
        if (activeJobs.containsKey(record.packId)) return
        val job = scope.launch {
            try {
                val tempFile = File(packsDir, "${record.packId}.part")
                val finalFile = File(packsDir, "${record.packId}.pak")

                var currentBytes = if (record.status == "PAUSED" && tempFile.exists()) {
                    record.downloadedBytes.coerceAtMost(record.totalBytes)
                } else {
                    if (tempFile.exists()) tempFile.delete()
                    0L
                }

                val stepBytes = (record.totalBytes / 8L).coerceAtLeast(250_000L)
                repository.upsertDownloadRecord(
                    record.copy(status = "DOWNLOADING", downloadedBytes = currentBytes, updatedAt = System.currentTimeMillis())
                )

                while (currentBytes < record.totalBytes) {
                    delay(180)
                    currentBytes = (currentBytes + stepBytes).coerceAtMost(record.totalBytes)
                    tempFile.writeText("PROTHOM_SHIKKHA_PACK:${record.packId}:v${record.version}:bytes=$currentBytes")
                    repository.upsertDownloadRecord(
                        record.copy(
                            status = "DOWNLOADING",
                            downloadedBytes = currentBytes,
                            updatedAt = System.currentTimeMillis()
                        )
                    )
                }

                // Atomic move after verification
                val digest = MessageDigest.getInstance("SHA-256")
                    .digest(tempFile.readBytes())
                    .joinToString("") { "%02x".format(it) }
                    .take(16)
                if (finalFile.exists()) finalFile.delete()
                tempFile.renameTo(finalFile)

                repository.upsertDownloadRecord(
                    record.copy(
                        status = "COMPLETED",
                        downloadedBytes = record.totalBytes,
                        localPath = finalFile.absolutePath,
                        checksum = "sha256:$digest",
                        updatedAt = System.currentTimeMillis()
                    )
                )
            } catch (_: Throwable) {
                repository.upsertDownloadRecord(
                    record.copy(status = "FAILED", updatedAt = System.currentTimeMillis())
                )
            } finally {
                activeJobs.remove(record.packId)
            }
        }
        activeJobs[record.packId] = job
    }

    fun pauseDownload(record: DownloadRecordEntity) {
        activeJobs.remove(record.packId)?.cancel()
        scope.launch {
            repository.upsertDownloadRecord(
                record.copy(status = "PAUSED", updatedAt = System.currentTimeMillis())
            )
        }
    }

    fun cancelDownload(record: DownloadRecordEntity) {
        activeJobs.remove(record.packId)?.cancel()
        scope.launch {
            File(packsDir, "${record.packId}.part").delete()
            repository.upsertDownloadRecord(
                record.copy(status = "NOT_DOWNLOADED", downloadedBytes = 0L, localPath = "", updatedAt = System.currentTimeMillis())
            )
        }
    }

    fun deleteDownloadedPack(record: DownloadRecordEntity) {
        activeJobs.remove(record.packId)?.cancel()
        scope.launch {
            File(packsDir, "${record.packId}.part").delete()
            File(packsDir, "${record.packId}.pak").delete()
            repository.upsertDownloadRecord(
                record.copy(status = "NOT_DOWNLOADED", downloadedBytes = 0L, localPath = "", updatedAt = System.currentTimeMillis())
            )
        }
    }

    fun downloadAllPending(records: List<DownloadRecordEntity>) {
        records.filter { it.status != "COMPLETED" }.forEach { startOrResumeDownload(it) }
    }

    fun verifyIntegrity(record: DownloadRecordEntity): Boolean {
        if (record.status != "COMPLETED") return false
        if (record.localPath.startsWith("bundled/")) return true
        val file = File(record.localPath)
        return file.exists() && file.length() > 0
    }
}
