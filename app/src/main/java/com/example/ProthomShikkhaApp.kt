package com.example

import android.app.Application
import com.example.audio.PagePreloadManager
import com.example.audio.VoiceEngine
import com.example.data.content.BookLibraryCatalog
import com.example.data.download.ContentDownloadManager
import com.example.data.local.AppDatabase
import com.example.data.local.LearningRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class ProthomShikkhaApp : Application() {

    lateinit var database: AppDatabase
        private set
    lateinit var repository: LearningRepository
        private set
    lateinit var voiceEngine: VoiceEngine
        private set
    lateinit var pagePreloadManager: PagePreloadManager
        private set
    lateinit var downloadManager: ContentDownloadManager
        private set

    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        database = AppDatabase.getInstance(this)
        repository = LearningRepository(
            progressDao = database.learningProgressDao(),
            bookmarkDao = database.bookmarkDao(),
            quizGameDao = database.quizGameDao(),
            downloadDao = database.downloadDao(),
            parentSettingsDao = database.parentSettingsDao()
        )
        voiceEngine = VoiceEngine(this)
        pagePreloadManager = PagePreloadManager()
        downloadManager = ContentDownloadManager(this, repository)

        appScope.launch {
            repository.ensureDefaultsInitialized(BookLibraryCatalog.initialDownloadPacks)
        }
    }

    override fun onTerminate() {
        voiceEngine.release()
        pagePreloadManager.clearCache()
        super.onTerminate()
    }
}
