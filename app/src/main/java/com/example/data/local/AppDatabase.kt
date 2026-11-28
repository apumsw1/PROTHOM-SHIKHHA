package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        LearningProgressEntity::class,
        BookmarkEntity::class,
        LastReadingPositionEntity::class,
        QuizAttemptEntity::class,
        GameProgressEntity::class,
        DownloadRecordEntity::class,
        ParentSettingsEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun learningProgressDao(): LearningProgressDao
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun quizGameDao(): QuizGameDao
    abstract fun downloadDao(): DownloadDao
    abstract fun parentSettingsDao(): ParentSettingsDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "prothom_shikkha_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
