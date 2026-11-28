package com.example.data.local

import com.example.domain.model.AgeGroup
import com.example.domain.model.LearningLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

class LearningRepository(
    private val progressDao: LearningProgressDao,
    private val bookmarkDao: BookmarkDao,
    private val quizGameDao: QuizGameDao,
    private val downloadDao: DownloadDao,
    private val parentSettingsDao: ParentSettingsDao
) {
    val allProgress: Flow<List<LearningProgressEntity>> = progressDao.observeAllProgress()
    val bookmarks: Flow<List<BookmarkEntity>> = bookmarkDao.observeBookmarks()
    val readingPositions: Flow<List<LastReadingPositionEntity>> = bookmarkDao.observeAllReadingPositions()
    val quizAttempts: Flow<List<QuizAttemptEntity>> = quizGameDao.observeQuizAttempts()
    val gameProgress: Flow<List<GameProgressEntity>> = quizGameDao.observeGameProgress()
    val downloads: Flow<List<DownloadRecordEntity>> = downloadDao.observeAllDownloads()

    val parentSettings: Flow<ParentSettingsEntity> = parentSettingsDao.observeSettings()
        .map { it ?: ParentSettingsEntity() }

    val totalStars: Flow<Int> = combine(
        progressDao.observeLearningStars(),
        quizGameDao.observeQuizStars(),
        quizGameDao.observeGameStars()
    ) { learning, quiz, game -> learning + quiz + game }

    suspend fun ensureDefaultsInitialized(initialPacks: List<DownloadRecordEntity>) {
        if (parentSettingsDao.getSettingsOnce() == null) {
            parentSettingsDao.upsertSettings(ParentSettingsEntity())
        }
        initialPacks.forEach { pack ->
            if (downloadDao.getDownloadById(pack.packId) == null) {
                downloadDao.upsertDownload(pack)
            }
        }
    }

    suspend fun markItemLearned(itemId: String, category: String, stars: Int = 1) {
        progressDao.upsertProgress(
            LearningProgressEntity(
                itemId = itemId,
                category = category,
                starsEarned = stars
            )
        )
    }

    suspend fun toggleBookmark(
        bookId: String,
        chapterIndex: Int,
        pageIndex: Int,
        pageTitleBn: String,
        currentlyBookmarked: Boolean
    ) {
        val id = "${bookId}_${chapterIndex}_${pageIndex}"
        if (currentlyBookmarked) {
            bookmarkDao.deleteBookmark(id)
        } else {
            bookmarkDao.upsertBookmark(
                BookmarkEntity(
                    bookmarkId = id,
                    bookId = bookId,
                    chapterIndex = chapterIndex,
                    pageIndex = pageIndex,
                    pageTitleBn = pageTitleBn
                )
            )
        }
    }

    suspend fun saveReadingPosition(bookId: String, chapterIndex: Int, pageIndex: Int) {
        bookmarkDao.upsertReadingPosition(
            LastReadingPositionEntity(
                bookId = bookId,
                chapterIndex = chapterIndex,
                pageIndex = pageIndex
            )
        )
    }

    suspend fun recordQuizAttempt(
        category: String,
        ageGroup: AgeGroup,
        score: Int,
        totalQuestions: Int
    ) {
        val stars = when {
            score == totalQuestions -> 3
            score >= (totalQuestions + 1) / 2 -> 2
            score > 0 -> 1
            else -> 0
        }
        quizGameDao.insertQuizAttempt(
            QuizAttemptEntity(
                category = category,
                ageGroupId = ageGroup.id,
                score = score,
                totalQuestions = totalQuestions,
                starsEarned = stars
            )
        )
    }

    suspend fun recordGameResult(gameId: String, score: Int, level: Int, starsEarned: Int) {
        quizGameDao.upsertGameProgress(
            GameProgressEntity(
                gameId = gameId,
                highScore = score,
                bestLevel = level,
                starsEarned = starsEarned
            )
        )
    }

    suspend fun updateAgeGroup(ageGroup: AgeGroup) {
        val current = parentSettingsDao.getSettingsOnce() ?: ParentSettingsEntity()
        parentSettingsDao.upsertSettings(
            current.copy(ageGroupId = ageGroup.id, updatedAt = System.currentTimeMillis())
        )
    }

    suspend fun updateLanguage(language: LearningLanguage) {
        val current = parentSettingsDao.getSettingsOnce() ?: ParentSettingsEntity()
        parentSettingsDao.upsertSettings(
            current.copy(languageId = language.id, updatedAt = System.currentTimeMillis())
        )
    }

    suspend fun updateParentSettings(transform: (ParentSettingsEntity) -> ParentSettingsEntity) {
        val current = parentSettingsDao.getSettingsOnce() ?: ParentSettingsEntity()
        parentSettingsDao.upsertSettings(
            transform(current).copy(updatedAt = System.currentTimeMillis())
        )
    }

    suspend fun upsertDownloadRecord(record: DownloadRecordEntity) {
        downloadDao.upsertDownload(record)
    }

    suspend fun resetAllLearningProgress() {
        progressDao.clearAllProgress()
        bookmarkDao.clearAllBookmarks()
        bookmarkDao.clearAllReadingPositions()
        quizGameDao.clearQuizAttempts()
        quizGameDao.clearGameProgress()
    }
}
