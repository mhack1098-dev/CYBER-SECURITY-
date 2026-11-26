package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AcademyProgressDao {
    @Query("SELECT * FROM academy_progress")
    fun observeAll(): Flow<List<AcademyProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: AcademyProgressEntity)

    @Query("DELETE FROM academy_progress")
    suspend fun clearAll()
}

@Dao
interface PracticeLabProgressDao {
    @Query("SELECT * FROM practice_lab_progress")
    fun observeAll(): Flow<List<PracticeLabProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: PracticeLabProgressEntity)

    @Query("DELETE FROM practice_lab_progress")
    suspend fun clearAll()
}

@Dao
interface ScanHistoryDao {
    @Query("SELECT * FROM scan_history ORDER BY checkedAt DESC LIMIT 15")
    fun observeRecent(): Flow<List<ScanHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: ScanHistoryEntity)

    @Query("DELETE FROM scan_history")
    suspend fun clearAll()
}

@Dao
interface ChatMessageDao {
    @Query("SELECT * FROM chat_messages ORDER BY id ASC")
    fun observeAll(): Flow<List<ChatMessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: ChatMessageEntity)

    @Query("DELETE FROM chat_messages")
    suspend fun clearAll()
}
