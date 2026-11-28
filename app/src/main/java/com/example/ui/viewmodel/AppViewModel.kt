package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ProthomShikkhaApp
import com.example.audio.NarrationSegment
import com.example.audio.PreloadStatus
import com.example.audio.VoiceUiState
import com.example.data.content.BookLibraryCatalog
import com.example.data.local.BookmarkEntity
import com.example.data.local.DownloadRecordEntity
import com.example.data.local.GameProgressEntity
import com.example.data.local.LastReadingPositionEntity
import com.example.data.local.LearningProgressEntity
import com.example.data.local.ParentSettingsEntity
import com.example.data.local.QuizAttemptEntity
import com.example.domain.model.AgeGroup
import com.example.domain.model.LearningBook
import com.example.domain.model.LearningLanguage
import com.example.domain.model.LearningPage
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class MainAppUiState(
    val settings: ParentSettingsEntity = ParentSettingsEntity(),
    val ageGroup: AgeGroup = AgeGroup.AGE_4_5,
    val language: LearningLanguage = LearningLanguage.BILINGUAL,
    val totalStars: Int = 0,
    val progressList: List<LearningProgressEntity> = emptyList(),
    val learnedItemIds: Set<String> = emptySet(),
    val bookmarks: List<BookmarkEntity> = emptyList(),
    val readingPositions: List<LastReadingPositionEntity> = emptyList(),
    val quizAttempts: List<QuizAttemptEntity> = emptyList(),
    val gameProgress: List<GameProgressEntity> = emptyList(),
    val downloads: List<DownloadRecordEntity> = BookLibraryCatalog.initialDownloadPacks
)

class AppViewModel(application: Application) : AndroidViewModel(application) {

    private val app = application as ProthomShikkhaApp
    private val repository = app.repository
    val voiceEngine = app.voiceEngine
    val preloadManager = app.pagePreloadManager
    val downloadManager = app.downloadManager

    val voiceState: StateFlow<VoiceUiState> = voiceEngine.state
    val preloadStatus: StateFlow<PreloadStatus> = preloadManager.status

    private val coreBundleFlow = combine(
        repository.parentSettings,
        repository.totalStars,
        repository.allProgress,
        repository.bookmarks,
        repository.readingPositions
    ) { settings, stars, progress, bookmarks, positions ->
        CoreBundle(settings, stars, progress, bookmarks, positions)
    }

    private val activityBundleFlow = combine(
        repository.quizAttempts,
        repository.gameProgress,
        repository.downloads
    ) { quizzes, games, downloads ->
        Triple(quizzes, games, downloads)
    }

    val uiState: StateFlow<MainAppUiState> = combine(
        coreBundleFlow,
        activityBundleFlow
    ) { core, act ->
        voiceEngine.updateSettings(
            rate = core.settings.speechRate,
            bengaliVoiceId = core.settings.bengaliVoiceId,
            englishVoiceId = core.settings.englishVoiceId
        )
        MainAppUiState(
            settings = core.settings,
            ageGroup = AgeGroup.fromId(core.settings.ageGroupId),
            language = LearningLanguage.fromId(core.settings.languageId),
            totalStars = core.stars,
            progressList = core.progress,
            learnedItemIds = core.progress.map { it.itemId }.toSet(),
            bookmarks = core.bookmarks,
            readingPositions = core.positions,
            quizAttempts = act.first,
            gameProgress = act.second,
            downloads = act.third.ifEmpty { BookLibraryCatalog.initialDownloadPacks }
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MainAppUiState()
    )

    private data class CoreBundle(
        val settings: ParentSettingsEntity,
        val stars: Int,
        val progress: List<LearningProgressEntity>,
        val bookmarks: List<BookmarkEntity>,
        val positions: List<LastReadingPositionEntity>
    )

    fun setAgeGroup(ageGroup: AgeGroup) {
        viewModelScope.launch { repository.updateAgeGroup(ageGroup) }
    }

    fun setLanguage(language: LearningLanguage) {
        viewModelScope.launch { repository.updateLanguage(language) }
    }

    fun markLearned(itemId: String, category: String, stars: Int = 1) {
        viewModelScope.launch { repository.markItemLearned(itemId, category, stars) }
    }

    // Mode A: Individual Touch-to-Speak
    fun speakTouchItem(elementId: String, text: String, isEnglish: Boolean = false, audioId: String = "") {
        voiceEngine.speakElement(elementId, text, isEnglish, audioId)
    }

    // Mode B: Full Page Narration
    fun startPageNarration(segments: List<NarrationSegment>) {
        voiceEngine.startPageNarration(segments)
    }

    fun pauseNarration() = voiceEngine.pauseNarration()
    fun resumeNarration() = voiceEngine.resumeNarration()
    fun replayVoice() = voiceEngine.replay()
    fun stopVoice() = voiceEngine.stopAll()

    fun prepareBookPages(book: LearningBook, flatPages: List<LearningPage>, currentIndex: Int) {
        preloadManager.preparePages(book, flatPages, currentIndex)
    }

    fun toggleBookmark(bookId: String, chapterIndex: Int, pageIndex: Int, pageTitleBn: String, currentlyBookmarked: Boolean) {
        viewModelScope.launch {
            repository.toggleBookmark(bookId, chapterIndex, pageIndex, pageTitleBn, currentlyBookmarked)
        }
    }

    fun saveReadingPosition(bookId: String, chapterIndex: Int, pageIndex: Int) {
        viewModelScope.launch {
            repository.saveReadingPosition(bookId, chapterIndex, pageIndex)
        }
    }

    fun recordQuizAttempt(category: String, score: Int, total: Int) {
        viewModelScope.launch {
            repository.recordQuizAttempt(category, uiState.value.ageGroup, score, total)
        }
    }

    fun recordGameResult(gameId: String, score: Int, level: Int, stars: Int) {
        viewModelScope.launch {
            repository.recordGameResult(gameId, score, level, stars)
        }
    }

    fun updateParentSettings(transform: (ParentSettingsEntity) -> ParentSettingsEntity) {
        viewModelScope.launch { repository.updateParentSettings(transform) }
    }

    fun startOrResumeDownload(record: DownloadRecordEntity) = downloadManager.startOrResumeDownload(record)
    fun pauseDownload(record: DownloadRecordEntity) = downloadManager.pauseDownload(record)
    fun cancelDownload(record: DownloadRecordEntity) = downloadManager.cancelDownload(record)
    fun deleteDownload(record: DownloadRecordEntity) = downloadManager.deleteDownloadedPack(record)
    fun downloadAllPending() = downloadManager.downloadAllPending(uiState.value.downloads)
    fun verifyPackIntegrity(record: DownloadRecordEntity): Boolean = downloadManager.verifyIntegrity(record)

    fun resetAllProgress() {
        viewModelScope.launch { repository.resetAllLearningProgress() }
    }
}
