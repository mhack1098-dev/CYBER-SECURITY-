package com.example.ui.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.AppLanguage
import com.example.core.UrlAnalysisResult
import com.example.core.UrlRiskLevel
import com.example.core.UrlSafetyAnalyzer
import com.example.data.local.AcademyProgressEntity
import com.example.data.local.ChatMessageEntity
import com.example.data.local.CyberDatabase
import com.example.data.local.PracticeLabProgressEntity
import com.example.data.local.ScanHistoryEntity
import com.example.data.local.UserPreferencesRepository
import com.example.data.local.UserSettings
import com.example.data.repository.AiCyberRepository
import com.example.data.repository.AiStreamEvent
import com.example.data.repository.CyberProgressRepository
import com.example.data.repository.IpInfoRepository
import com.example.data.repository.LocalNetworkInterfaceInfo
import com.example.data.repository.PublicIpGeoInfo
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private const val TAG = "CyberViewModel"

sealed interface PublicIpUiState {
    data object Idle : PublicIpUiState
    data object Loading : PublicIpUiState
    data class Success(val info: PublicIpGeoInfo) : PublicIpUiState
    data class Error(val message: String) : PublicIpUiState
}

sealed interface AiChatUiState {
    data object Idle : AiChatUiState
    data object Loading : AiChatUiState
    data class Streaming(val partialReply: String) : AiChatUiState
    data class Error(val message: String) : AiChatUiState
}

class CyberViewModel(application: Application) : AndroidViewModel(application) {

    private val database = CyberDatabase.getInstance(application)
    private val progressRepo = CyberProgressRepository(database)
    private val prefsRepo = UserPreferencesRepository(application)
    private val ipRepo = IpInfoRepository()
    private val aiRepo = AiCyberRepository()

    val settings: StateFlow<UserSettings> = prefsRepo.settingsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), UserSettings())

    val academyProgress: StateFlow<List<AcademyProgressEntity>> = progressRepo.academyProgress
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val labProgress: StateFlow<List<PracticeLabProgressEntity>> = progressRepo.labProgress
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val recentScans: StateFlow<List<ScanHistoryEntity>> = progressRepo.recentScans
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val chatMessages: StateFlow<List<ChatMessageEntity>> = progressRepo.chatMessages
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _urlInput = MutableStateFlow("")
    val urlInput: StateFlow<String> = _urlInput.asStateFlow()

    private val _isAnalyzingUrl = MutableStateFlow(false)
    val isAnalyzingUrl: StateFlow<Boolean> = _isAnalyzingUrl.asStateFlow()

    private val _urlAnalysis = MutableStateFlow<UrlAnalysisResult?>(null)
    val urlAnalysis: StateFlow<UrlAnalysisResult?> = _urlAnalysis.asStateFlow()

    private val _localInterfaces = MutableStateFlow<List<LocalNetworkInterfaceInfo>>(emptyList())
    val localInterfaces: StateFlow<List<LocalNetworkInterfaceInfo>> = _localInterfaces.asStateFlow()

    private val _publicIpState = MutableStateFlow<PublicIpUiState>(PublicIpUiState.Idle)
    val publicIpState: StateFlow<PublicIpUiState> = _publicIpState.asStateFlow()

    private val _aiChatState = MutableStateFlow<AiChatUiState>(AiChatUiState.Idle)
    val aiChatState: StateFlow<AiChatUiState> = _aiChatState.asStateFlow()

    private val _statusBanner = MutableStateFlow<String?>(null)
    val statusBanner: StateFlow<String?> = _statusBanner.asStateFlow()

    private var aiJob: Job? = null

    init {
        refreshLocalInterfaces()
    }

    fun updateUrlInput(value: String) {
        _urlInput.value = value
    }

    fun analyzeUrl(rawUrl: String, source: String = "LINK_CHECKER") {
        viewModelScope.launch {
            _urlInput.value = rawUrl
            _isAnalyzingUrl.value = true
            delay(220)
            val result = UrlSafetyAnalyzer.analyze(rawUrl, settings.value.language)
            _urlAnalysis.value = result
            _isAnalyzingUrl.value = false
            if (result.riskLevel != UrlRiskLevel.INVALID) {
                progressRepo.recordScan(
                    url = result.normalizedUrl,
                    riskLevel = result.riskLevel.name,
                    source = source
                )
            }
        }
    }

    fun analyzeUrlQuick(rawUrl: String): UrlAnalysisResult {
        return UrlSafetyAnalyzer.analyze(rawUrl, settings.value.language)
    }

    fun recordQrScan(payload: String, riskLevel: String) {
        viewModelScope.launch {
            progressRepo.recordScan(
                url = payload,
                riskLevel = riskLevel,
                source = "QR_SCANNER"
            )
        }
    }

    fun refreshLocalInterfaces() {
        viewModelScope.launch {
            _localInterfaces.value = ipRepo.readLocalInterfaces()
        }
    }

    fun lookupConsentedPublicIp() {
        viewModelScope.launch {
            _publicIpState.value = PublicIpUiState.Loading
            try {
                val info = ipRepo.fetchConsentedPublicIpInfo()
                _publicIpState.value = PublicIpUiState.Success(info)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Public IP lookup failed", e)
                _publicIpState.value = PublicIpUiState.Error(
                    e.localizedMessage ?: "Unable to fetch public IP information. Check internet connectivity."
                )
            }
        }
    }

    fun clearPublicIpResult() {
        _publicIpState.value = PublicIpUiState.Idle
    }

    fun markAcademyModuleCompleted(moduleId: String, quizPassed: Boolean) {
        viewModelScope.launch {
            progressRepo.setAcademyModuleProgress(
                moduleId = moduleId,
                completed = true,
                quizPassed = quizPassed
            )
        }
    }

    fun markChallengeSolved(challengeId: String, xpReward: Int, hintsUsed: Int) {
        viewModelScope.launch {
            progressRepo.markLabChallengeSolved(
                challengeId = challengeId,
                xpEarned = xpReward,
                hintsUsed = hintsUsed
            )
        }
    }

    fun sendAiMessage(prompt: String) {
        val trimmed = prompt.trim()
        if (trimmed.isEmpty() || _aiChatState.value is AiChatUiState.Loading || _aiChatState.value is AiChatUiState.Streaming) {
            return
        }

        aiJob?.cancel()
        aiJob = viewModelScope.launch {
            val historySnapshot = chatMessages.value.map { it.role to it.content }
            progressRepo.saveChatMessage(role = "user", content = trimmed)
            _aiChatState.value = AiChatUiState.Loading
            try {
                aiRepo.streamReply(
                    history = historySnapshot,
                    userPrompt = trimmed,
                    language = settings.value.language
                ).collect { event ->
                    when (event) {
                        is AiStreamEvent.Chunk -> {
                            _aiChatState.value = AiChatUiState.Streaming(event.accumulatedText)
                        }
                        is AiStreamEvent.Completed -> {
                            progressRepo.saveChatMessage(role = "model", content = event.finalText)
                            _aiChatState.value = AiChatUiState.Idle
                        }
                    }
                }
            } catch (e: CancellationException) {
                _aiChatState.value = AiChatUiState.Idle
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI assistant streaming failed", e)
                _aiChatState.value = AiChatUiState.Error(
                    e.localizedMessage ?: "AI Cyber Assistant could not respond right now. Please try again."
                )
            }
        }
    }

    fun clearChatHistory() {
        aiJob?.cancel()
        viewModelScope.launch {
            progressRepo.clearChatHistory()
            _aiChatState.value = AiChatUiState.Idle
        }
    }

    fun setLanguage(language: AppLanguage) {
        viewModelScope.launch {
            prefsRepo.setLanguage(language)
        }
    }

    fun setDarkTheme(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepo.setDarkTheme(enabled)
        }
    }

    fun clearAllAppData() {
        aiJob?.cancel()
        viewModelScope.launch {
            progressRepo.clearAllAppData()
            prefsRepo.resetAll()
            _urlInput.value = ""
            _urlAnalysis.value = null
            _publicIpState.value = PublicIpUiState.Idle
            _aiChatState.value = AiChatUiState.Idle
            _statusBanner.value = "All local progress, scan history, chat, and preferences cleared."
        }
    }

    fun dismissStatusBanner() {
        _statusBanner.value = null
    }
}
