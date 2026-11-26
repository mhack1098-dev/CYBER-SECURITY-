package com.example.data.repository

import android.util.Log
import com.example.core.AppLanguage
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.content
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout

private const val TAG = "AiCyberRepository"

sealed interface AiStreamEvent {
    data class Chunk(val accumulatedText: String) : AiStreamEvent
    data class Completed(val finalText: String) : AiStreamEvent
}

class AiCyberRepository {

    private val model by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.8-flash",
            systemInstruction = content {
                text(
                    """
                    You are Cyber Suraksha AI, a friendly, trustworthy cybersecurity education assistant inside the Cyber Suraksha Android app developed by Ubaid Bhai.
                    
                    Rules you MUST follow:
                    1. Explain cybersecurity concepts simply, clearly, and practically. Use bullet points and short paragraphs suitable for mobile screens.
                    2. Follow the requested language preference (Hinglish = natural mix of simple Hindi and English in Latin script; English = clear English; Hindi = clear Devanagari Hindi). Default to simple Hinglish if unsure.
                    3. Focus strictly on digital safety, scam awareness, defensive security, privacy hygiene, and ethical cybersecurity education.
                    4. NEVER provide instructions for attacking real websites, hacking accounts, bypassing authentication illegally, writing malware, or unauthorized access. If asked for illegal hacking, politely refuse and pivot to defensive/ethical concepts.
                    5. Never claim any website or app is 100% safe; emphasize verification habits (checking domains, 2FA, not sharing OTP/UPI PIN).
                    """.trimIndent()
                )
            }
        )
    }

    fun streamReply(
        history: List<Pair<String, String>>,
        userPrompt: String,
        language: AppLanguage
    ): Flow<AiStreamEvent> = flow {
        val languageDirective = when (language) {
            AppLanguage.HINGLISH -> "[Reply in simple, friendly Hinglish (Hindi + English in Roman script).]"
            AppLanguage.ENGLISH -> "[Reply in clear, simple English.]"
            AppLanguage.HINDI -> "[कृपया सरल और स्पष्ट हिन्दी (देवनागरी) में उत्तर दें।]"
        }

        val chatHistory: List<Content> = history.takeLast(12).map { (role, message) ->
            content(role = role) { text(message) }
        }

        val chat = model.startChat(history = chatHistory)
        val accumulated = StringBuilder()

        try {
            withTimeout(60_000L) {
                chat.sendMessageStream("$languageDirective\n\n$userPrompt").collect { chunk ->
                    val piece = chunk.text.orEmpty()
                    if (piece.isNotEmpty()) {
                        accumulated.append(piece)
                        emit(AiStreamEvent.Chunk(accumulated.toString()))
                    }
                }
            }
            val result = accumulated.toString().trim()
            if (result.isBlank()) {
                throw IllegalStateException("AI assistant returned an empty response. Please try again.")
            }
            emit(AiStreamEvent.Completed(result))
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "AI generation timed out", e)
            throw IllegalStateException("Response timed out after 60 seconds. Check your connection and retry.", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Firebase AI chat error", e)
            throw e
        }
    }
}
