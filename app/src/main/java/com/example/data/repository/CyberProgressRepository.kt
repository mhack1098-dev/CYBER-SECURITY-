package com.example.data.repository

import com.example.data.local.AcademyProgressEntity
import com.example.data.local.ChatMessageEntity
import com.example.data.local.CyberDatabase
import com.example.data.local.PracticeLabProgressEntity
import com.example.data.local.ScanHistoryEntity
import kotlinx.coroutines.flow.Flow

class CyberProgressRepository(private val database: CyberDatabase) {

    private val academyDao = database.academyProgressDao()
    private val labDao = database.practiceLabProgressDao()
    private val scanDao = database.scanHistoryDao()
    private val chatDao = database.chatMessageDao()

    val academyProgress: Flow<List<AcademyProgressEntity>> = academyDao.observeAll()
    val labProgress: Flow<List<PracticeLabProgressEntity>> = labDao.observeAll()
    val recentScans: Flow<List<ScanHistoryEntity>> = scanDao.observeRecent()
    val chatMessages: Flow<List<ChatMessageEntity>> = chatDao.observeAll()

    suspend fun setAcademyModuleProgress(moduleId: String, completed: Boolean, quizPassed: Boolean) {
        academyDao.upsert(
            AcademyProgressEntity(
                moduleId = moduleId,
                completed = completed,
                quizPassed = quizPassed
            )
        )
    }

    suspend fun markLabChallengeSolved(challengeId: String, xpEarned: Int, hintsUsed: Int) {
        labDao.upsert(
            PracticeLabProgressEntity(
                challengeId = challengeId,
                solved = true,
                xpEarned = xpEarned,
                hintsUsed = hintsUsed
            )
        )
    }

    suspend fun recordScan(url: String, riskLevel: String, source: String) {
        scanDao.insert(
            ScanHistoryEntity(
                url = url,
                riskLevel = riskLevel,
                source = source
            )
        )
    }

    suspend fun saveChatMessage(role: String, content: String) {
        chatDao.insert(ChatMessageEntity(role = role, content = content))
    }

    suspend fun clearChatHistory() {
        chatDao.clearAll()
    }

    suspend fun clearAllAppData() {
        academyDao.clearAll()
        labDao.clearAll()
        scanDao.clearAll()
        chatDao.clearAll()
    }
}
