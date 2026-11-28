package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LearningProgressDao {
    @Query("SELECT * FROM learning_progress ORDER BY completedAt DESC")
    fun observeAllProgress(): Flow<List<LearningProgressEntity>>

    @Query("SELECT COALESCE(SUM(starsEarned), 0) FROM learning_progress")
    fun observeLearningStars(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProgress(entry: LearningProgressEntity)

    @Query("DELETE FROM learning_progress")
    suspend fun clearAllProgress()
}

@Dao
interface BookmarkDao {
    @Query("SELECT * FROM bookmarks ORDER BY createdAt DESC")
    fun observeBookmarks(): Flow<List<BookmarkEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertBookmark(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE bookmarkId = :bookmarkId")
    suspend fun deleteBookmark(bookmarkId: String)

    @Query("SELECT * FROM last_reading_position")
    fun observeAllReadingPositions(): Flow<List<LastReadingPositionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertReadingPosition(position: LastReadingPositionEntity)

    @Query("DELETE FROM bookmarks")
    suspend fun clearAllBookmarks()

    @Query("DELETE FROM last_reading_position")
    suspend fun clearAllReadingPositions()
}

@Dao
interface QuizGameDao {
    @Query("SELECT * FROM quiz_attempts ORDER BY timestamp DESC")
    fun observeQuizAttempts(): Flow<List<QuizAttemptEntity>>

    @Query("SELECT COALESCE(SUM(starsEarned), 0) FROM quiz_attempts")
    fun observeQuizStars(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizAttempt(attempt: QuizAttemptEntity)

    @Query("SELECT * FROM game_progress")
    fun observeGameProgress(): Flow<List<GameProgressEntity>>

    @Query("SELECT COALESCE(SUM(starsEarned), 0) FROM game_progress")
    fun observeGameStars(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertGameProgress(progress: GameProgressEntity)

    @Query("DELETE FROM quiz_attempts")
    suspend fun clearQuizAttempts()

    @Query("DELETE FROM game_progress")
    suspend fun clearGameProgress()
}

@Dao
interface DownloadDao {
    @Query("SELECT * FROM download_records ORDER BY packType, packId")
    fun observeAllDownloads(): Flow<List<DownloadRecordEntity>>

    @Query("SELECT * FROM download_records WHERE packId = :packId LIMIT 1")
    suspend fun getDownloadById(packId: String): DownloadRecordEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDownload(record: DownloadRecordEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDownloads(records: List<DownloadRecordEntity>)
}

@Dao
interface ParentSettingsDao {
    @Query("SELECT * FROM parent_settings WHERE id = 1 LIMIT 1")
    fun observeSettings(): Flow<ParentSettingsEntity?>

    @Query("SELECT * FROM parent_settings WHERE id = 1 LIMIT 1")
    suspend fun getSettingsOnce(): ParentSettingsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSettings(settings: ParentSettingsEntity)
}
