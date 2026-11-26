package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PhoneInTalk
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.AppLanguage
import com.example.core.tr
import com.example.data.content.ScamAndLabCurriculum
import com.example.ui.components.CyberCard
import com.example.ui.components.CyberTopBar
import com.example.ui.theme.CyberAmber
import com.example.ui.theme.CyberCrimson
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.NeonGreen

@Composable
fun ScamAwarenessScreen(
    language: AppLanguage,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val topics = remember(language) { ScamAndLabCurriculum.getScamTopics(language) }
    val messageExamples = remember(language) { ScamAndLabCurriculum.getMessageExamples(language) }
    val revealedMap = remember { mutableStateMapOf<String, Boolean>() }

    Column(modifier = modifier.fillMaxSize()) {
        CyberTopBar(
            title = tr(language, "Scam Awareness", "Scam Awareness", "स्कैम जागरूकता"),
            onBack = onBack
        )

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(topics) { topic ->
                    CyberCard(borderColor = CyberAmber.copy(alpha = 0.5f)) {
                        Surface(
                            color = CyberAmber.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = topic.badge,
                                style = MaterialTheme.typography.labelSmall,
                                color = CyberAmber,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = topic.title,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = topic.explanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = tr(language, "Red Flags:", "Warning Signs:", "खतरे के संकेत:"),
                            style = MaterialTheme.typography.labelMedium,
                            color = CyberCrimson
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        topic.redFlags.forEach { flag ->
                            Row(
                                modifier = Modifier.padding(vertical = 3.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ReportProblem,
                                    contentDescription = null,
                                    tint = CyberCrimson,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = flag,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = tr(language, "Safety Rules:", "How to Stay Safe:", "बचाव के नियम:"),
                            style = MaterialTheme.typography.labelMedium,
                            color = NeonGreen
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        topic.protectionSteps.forEach { step ->
                            Row(
                                modifier = Modifier.padding(vertical = 3.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = null,
                                    tint = NeonGreen,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = step,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                item {
                    Text(
                        text = tr(
                            language,
                            "SUSPICIOUS MESSAGE EXAMPLES (TAP TO SPOT RED FLAGS)",
                            "SUSPICIOUS MESSAGE EXAMPLES (INSPECT RED FLAGS)",
                            "संदिग्ध संदेश के उदाहरण"
                        ),
                        style = MaterialTheme.typography.labelMedium,
                        color = ElectricBlue,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                }

                items(messageExamples) { msg ->
                    val revealed = revealedMap[msg.id] == true
                    CyberCard(borderColor = ElectricBlue.copy(alpha = 0.45f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = msg.channel,
                                style = MaterialTheme.typography.labelMedium,
                                color = ElectricBlue
                            )
                            Text(
                                text = msg.senderLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = msg.messageBody,
                                style = MaterialTheme.typography.bodyMedium.copy(fontFamily = JetBrainsMonoFamily),
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedButton(
                            onClick = { revealedMap[msg.id] = !revealed },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("reveal_flags_${msg.id}"),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                if (revealed) {
                                    tr(language, "Hide Red Flags", "Hide Analysis", "विश्लेषण छुपाएं")
                                } else {
                                    tr(language, "Inspect Red Flags", "Spot Red Flags", "खतरे के संकेत देखें")
                                }
                            )
                        }
                        AnimatedVisibility(visible = revealed) {
                            Column(modifier = Modifier.padding(top = 10.dp)) {
                                msg.redFlags.forEach { rf ->
                                    Text(
                                        text = "• $rf",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = CyberCrimson,
                                        modifier = Modifier.padding(vertical = 2.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "${tr(language, "Safe Action:", "Safe Action:", "सुरक्षित कदम:")} ${msg.safeAction}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = NeonGreen,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }

                // National Cybercrime Helpline & Safety Recommendations Card
                item {
                    CyberCard(
                        borderColor = NeonGreen.copy(alpha = 0.65f),
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.25f)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.PhoneInTalk,
                                contentDescription = null,
                                tint = NeonGreen,
                                modifier = Modifier.size(26.dp)
                            )
                            Text(
                                text = tr(
                                    language,
                                    "Cyber Fraud Emergency (India): 1930",
                                    "Cyber Fraud Reporting & Safety",
                                    "साइबर ठगी हेल्पलाइन (भारत): 1930"
                                ),
                                style = MaterialTheme.typography.titleMedium,
                                color = NeonGreen
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = tr(
                                language,
                                "• Bank/UPI fraud hone par turant 1930 par call karein aur cybercrime.gov.in par report darj karein.\n• Apna OTP, UPI PIN, CVV, ya screen-sharing code kabhi kisi ko na dein.\n• Har account par Two-Factor Authentication (2FA) hamesha ON rakhein.",
                                "• Call your national cyber helpline (1930 in India) immediately and report at cybercrime.gov.in.\n• Never share OTPs, UPI PINs, CVVs, or remote screen access.\n• Enable Two-Factor Authentication (2FA) on email, banking, and social accounts.",
                                "• धोखाधड़ी होने पर तुरंत 1930 पर कॉल करें और cybercrime.gov.in पर रिपोर्ट करें।\n• कभी भी OTP, UPI पिन, CVV या स्क्रीन-शेयरिंग कोड साझा न करें।"
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}
