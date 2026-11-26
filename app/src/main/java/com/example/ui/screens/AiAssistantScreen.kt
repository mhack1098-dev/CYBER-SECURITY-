package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material3.AssistChip
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.core.AppLanguage
import com.example.core.tr
import com.example.data.local.ChatMessageEntity
import com.example.ui.components.CyberCard
import com.example.ui.components.CyberTopBar
import com.example.ui.theme.CyberCrimson
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.NeonGreen
import com.example.ui.viewmodel.AiChatUiState

@Composable
fun AiAssistantScreen(
    language: AppLanguage,
    messages: List<ChatMessageEntity>,
    chatState: AiChatUiState,
    onSendMessage: (String) -> Unit,
    onClearChat: () -> Unit,
    onBack: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    val quickPrompts = remember(language) {
        listOf(
            tr(language, "Phishing link kaise pehchane?", "How do I spot a phishing link?", "फ़िशिंग लिंक कैसे पहचानें?"),
            tr(language, "UPI scam se kaise bache?", "How to stay safe from UPI scams?", "UPI ठगी से कैसे बचें?"),
            tr(language, "OWASP Top 10 simple mein samjhao", "Explain OWASP Top 10 simply", "OWASP टॉप 10 सरल भाषा में समझाएं"),
            tr(language, "Strong password kaise banaye?", "How to create a strong password?", "मजबूत पासवर्ड कैसे बनाएं?")
        )
    }

    LaunchedEffect(messages.size, chatState) {
        val totalItems = messages.size + if (chatState is AiChatUiState.Streaming || chatState is AiChatUiState.Loading) 1 else 0
        if (totalItems > 0) {
            listState.animateScrollToItem(totalItems - 1)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
    ) {
        CyberTopBar(
            title = tr(language, "AI Cyber Assistant", "AI Cyber Assistant", "AI साइबर सहायक"),
            onBack = onBack,
            actions = {
                if (messages.isNotEmpty()) {
                    IconButton(
                        onClick = onClearChat,
                        modifier = Modifier.testTag("ai_clear_chat_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.DeleteSweep,
                            contentDescription = "Clear chat history",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (messages.isEmpty() && chatState is AiChatUiState.Idle) {
                    item {
                        CyberCard(borderColor = ElectricBlue.copy(alpha = 0.55f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AutoAwesome,
                                    contentDescription = null,
                                    tint = ElectricBlue,
                                    modifier = Modifier.size(26.dp)
                                )
                                Text(
                                    text = tr(
                                        language,
                                        "Namaste! Main Cyber Suraksha AI hoon.",
                                        "Hello! I am Cyber Suraksha AI.",
                                        "नमस्ते! मैं Cyber Suraksha AI हूँ।"
                                    ),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = ElectricBlue
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = tr(
                                    language,
                                    "Mujhse cybersecurity, phishing, networking, Linux ya ethical hacking concepts simple Hinglish mein poochhein. (Zero API keys stored in app code.)",
                                    "Ask me anything about digital safety, phishing, networking, or ethical cybersecurity defense. Powered securely with zero hardcoded API keys.",
                                    "मुझसे साइबर सुरक्षा, फ़िशिंग, नेटवर्किंग या डिजिटल सुरक्षा से जुड़ा कोई भी सवाल पूछें।"
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                items(messages) { msg ->
                    val isUser = msg.role == "user"
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
                    ) {
                        Surface(
                            color = if (isUser) {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant
                            },
                            border = BorderStroke(
                                1.dp,
                                if (isUser) NeonGreen.copy(alpha = 0.5f) else ElectricBlue.copy(alpha = 0.45f)
                            ),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.widthIn(max = 520.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = if (isUser) "YOU" else "CYBER SURAKSHA AI",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isUser) NeonGreen else ElectricBlue
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = msg.content,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                if (chatState is AiChatUiState.Loading) {
                    item {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, ElectricBlue.copy(alpha = 0.4f))
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    strokeWidth = 2.dp,
                                    color = ElectricBlue
                                )
                                Text(
                                    text = tr(language, "Soch raha hoon...", "Thinking...", "उत्तर तैयार हो रहा है..."),
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }

                if (chatState is AiChatUiState.Streaming) {
                    item {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, ElectricBlue.copy(alpha = 0.5f)),
                            modifier = Modifier.widthIn(max = 520.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = "CYBER SURAKSHA AI • STREAMING",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ElectricBlue
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = chatState.partialReply,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                if (chatState is AiChatUiState.Error) {
                    item {
                        Surface(
                            color = CyberCrimson.copy(alpha = 0.14f),
                            border = BorderStroke(1.dp, CyberCrimson.copy(alpha = 0.6f)),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ErrorOutline,
                                    contentDescription = null,
                                    tint = CyberCrimson
                                )
                                Text(
                                    text = chatState.message,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }

        // Quick Suggestions + Message Composer
        Surface(
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .align(Alignment.CenterHorizontally)
                    .padding(horizontal = 12.dp, vertical = 10.dp)
            ) {
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    quickPrompts.forEach { prompt ->
                        AssistChip(
                            onClick = { onSendMessage(prompt) },
                            label = { Text(prompt) }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("ai_chat_input"),
                        placeholder = {
                            Text(
                                tr(
                                    language,
                                    "Cybersecurity sawal poochhein...",
                                    "Ask a cybersecurity question...",
                                    "साइबर सुरक्षा सवाल पूछें..."
                                )
                            )
                        },
                        maxLines = 3,
                        shape = RoundedCornerShape(14.dp)
                    )
                    val isBusy = chatState is AiChatUiState.Loading || chatState is AiChatUiState.Streaming
                    Surface(
                        color = if (inputText.isNotBlank() && !isBusy) NeonGreen else MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        IconButton(
                            onClick = {
                                val textToSend = inputText
                                inputText = ""
                                onSendMessage(textToSend)
                            },
                            enabled = inputText.isNotBlank() && !isBusy,
                            modifier = Modifier
                                .size(50.dp)
                                .testTag("ai_send_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Send,
                                contentDescription = "Send message",
                                tint = if (inputText.isNotBlank() && !isBusy) {
                                    MaterialTheme.colorScheme.onPrimary
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
