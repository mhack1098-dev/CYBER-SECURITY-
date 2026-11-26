package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "academy_progress")
data class AcademyProgressEntity(
    @PrimaryKey val moduleId: String,
    val completed: Boolean,
    val quizPassed: Boolean,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "practice_lab_progress")
data class PracticeLabProgressEntity(
    @PrimaryKey val challengeId: String,
    val solved: Boolean,
    val xpEarned: Int,
    val hintsUsed: Int,
    val solvedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "scan_history")
data class ScanHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val url: String,
    val riskLevel: String,
    val source: String,
    val checkedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val role: String,
    val content: String,
    val timestamp: Long = System.currentTimeMillis()
)
