package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        AcademyProgressEntity::class,
        PracticeLabProgressEntity::class,
        ScanHistoryEntity::class,
        ChatMessageEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class CyberDatabase : RoomDatabase() {
    abstract fun academyProgressDao(): AcademyProgressDao
    abstract fun practiceLabProgressDao(): PracticeLabProgressDao
    abstract fun scanHistoryDao(): ScanHistoryDao
    abstract fun chatMessageDao(): ChatMessageDao

    companion object {
        @Volatile
        private var INSTANCE: CyberDatabase? = null

        fun getInstance(context: Context): CyberDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    CyberDatabase::class.java,
                    "cyber_suraksha_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
