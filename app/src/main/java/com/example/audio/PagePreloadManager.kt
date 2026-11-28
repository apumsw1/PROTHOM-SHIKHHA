package com.example.audio

import com.example.domain.model.LearningBook
import com.example.domain.model.LearningPage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class PreloadedPageData(
    val pageId: String,
    val segments: List<NarrationSegment>,
    val illustrationKey: String,
    val preparedAtMs: Long = System.currentTimeMillis()
)

data class PreloadStatus(
    val currentPageReady: Boolean = false,
    val nextPageReady: Boolean = false,
    val cachedPageCount: Int = 0
)

/**
 * Bounded LRU page & audio-manifest preloader (never loads an entire book into RAM).
 * Priority 1: Current page audio manifest
 * Priority 2: Current page illustration metadata
 * Priority 3: Next page audio manifest
 * Priority 4: Next page content
 */
class PagePreloadManager(private val maxEntries: Int = 6) {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var activeJob: Job? = null

    private val lock = Any()
    private val pageCache = object : LinkedHashMap<String, PreloadedPageData>(maxEntries + 1, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<String, PreloadedPageData>?): Boolean {
            return size > maxEntries
        }
    }

    private val _status = MutableStateFlow(PreloadStatus())
    val status: StateFlow<PreloadStatus> = _status.asStateFlow()

    fun preparePages(book: LearningBook, flatPages: List<LearningPage>, currentIndex: Int) {
        activeJob?.cancel()
        activeJob = scope.launch {
            val current = flatPages.getOrNull(currentIndex)
            if (current != null) {
                ensurePrepared(current)
            }
            val next = flatPages.getOrNull(currentIndex + 1)
            if (next != null) {
                ensurePrepared(next)
            }
            val (curOk, nextOk, count) = synchronized(lock) {
                Triple(
                    current != null && pageCache.containsKey(current.id),
                    next == null || pageCache.containsKey(next.id),
                    pageCache.size
                )
            }
            _status.value = PreloadStatus(
                currentPageReady = curOk,
                nextPageReady = nextOk,
                cachedPageCount = count
            )
        }
    }

    fun getSegmentsForPage(page: LearningPage): List<NarrationSegment> {
        synchronized(lock) {
            pageCache[page.id]?.let { return it.segments }
        }
        return ensurePrepared(page).segments
    }

    fun cachedCount(): Int = synchronized(lock) { pageCache.size }

    private fun ensurePrepared(page: LearningPage): PreloadedPageData {
        synchronized(lock) {
            pageCache[page.id]?.let { return it }
        }
        val segments = page.readableElementsInOrder.mapNotNull { el ->
            val spoken = el.speakableText()
            if (spoken.isBlank()) null
            else NarrationSegment(
                elementId = el.id,
                text = spoken,
                isEnglish = el.isEnglishPrimary,
                audioAssetId = el.audioAssetId
            )
        }
        val data = PreloadedPageData(
            pageId = page.id,
            segments = segments,
            illustrationKey = page.illustrationKey
        )
        synchronized(lock) {
            pageCache[page.id] = data
        }
        return data
    }

    fun cancelPending() {
        activeJob?.cancel()
        activeJob = null
    }

    fun clearCache() {
        cancelPending()
        synchronized(lock) { pageCache.clear() }
        _status.value = PreloadStatus()
    }
}
