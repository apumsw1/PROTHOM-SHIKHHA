package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "learning_progress")
data class LearningProgressEntity(
    @PrimaryKey val itemId: String,
    val category: String,
    val starsEarned: Int = 1,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val bookmarkId: String,
    val bookId: String,
    val chapterIndex: Int,
    val pageIndex: Int,
    val pageTitleBn: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "last_reading_position")
data class LastReadingPositionEntity(
    @PrimaryKey val bookId: String,
    val chapterIndex: Int,
    val pageIndex: Int,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val category: String,
    val ageGroupId: String,
    val score: Int,
    val totalQuestions: Int,
    val starsEarned: Int,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "game_progress")
data class GameProgressEntity(
    @PrimaryKey val gameId: String,
    val highScore: Int = 0,
    val bestLevel: Int = 1,
    val starsEarned: Int = 0,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "download_records")
data class DownloadRecordEntity(
    @PrimaryKey val packId: String,
    val titleBn: String,
    val titleEn: String,
    val packType: String, // BOOK, CHAPTER, AUDIO, VIDEO
    val totalBytes: Long,
    val downloadedBytes: Long,
    val status: String, // NOT_DOWNLOADED, DOWNLOADING, PAUSED, COMPLETED, FAILED
    val version: Int = 1,
    val localPath: String = "",
    val checksum: String = "",
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "parent_settings")
data class ParentSettingsEntity(
    @PrimaryKey val id: Int = 1,
    val ageGroupId: String = "4-5",
    val languageId: String = "both",
    val bengaliVoiceId: String = "bn_neural_friendly",
    val englishVoiceId: String = "en_neural_warm",
    val speechRate: Float = 0.92f,
    val animationsEnabled: Boolean = true,
    val backgroundAudioEnabled: Boolean = false,
    val screenTimeLimitMinutes: Int = 30,
    val parentPin: String = "1234",
    val updatedAt: Long = System.currentTimeMillis()
)
