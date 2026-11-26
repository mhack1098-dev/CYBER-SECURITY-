package com.example.ui.screens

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
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.core.AppLanguage
import com.example.core.tr
import com.example.data.content.AcademyCurriculum
import com.example.ui.components.CyberCard
import com.example.ui.components.CyberTopBar
import com.example.ui.components.GlowActionButton
import com.example.ui.theme.CyberAmber
import com.example.ui.theme.CyberCrimson
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.NeonGreen

@Composable
fun AcademyDetailScreen(
    moduleId: String,
    language: AppLanguage,
    isAlreadyCompleted: Boolean,
    onMarkCompleted: (String, Boolean) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val module = remember(moduleId, language) {
        AcademyCurriculum.getModules(language).firstOrNull { it.id == moduleId }
            ?: AcademyCurriculum.getModules(language).first()
    }

    var selectedOption by remember(moduleId) { mutableIntStateOf(-1) }
    var quizSubmitted by remember(moduleId) { mutableStateOf(false) }
    val quizCorrect = quizSubmitted && selectedOption == module.quiz.correctIndex

    Column(modifier = modifier.fillMaxSize()) {
        CyberTopBar(
            title = "Module 0${module.number}",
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
                item {
                    CyberCard(borderColor = ElectricBlue.copy(alpha = 0.55f)) {
                        Text(
                            text = "${module.levelLabel} • ${module.durationMinutes} min",
                            style = MaterialTheme.typography.labelMedium,
                            color = ElectricBlue
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = module.title,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = module.overview,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                item {
                    CyberCard {
                        Text(
                            text = tr(language, "Key Takeaways", "Core Concepts", "मुख्य बिंदु"),
                            style = MaterialTheme.typography.titleMedium,
                            color = NeonGreen
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        module.keyPoints.forEach { point ->
                            Row(
                                modifier = Modifier.padding(vertical = 4.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = null,
                                    tint = NeonGreen,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = point,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                item {
                    CyberCard(
                        borderColor = MaterialTheme.colorScheme.outline,
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Terminal,
                                contentDescription = null,
                                tint = ElectricBlue,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = module.terminalSampleTitle,
                                style = MaterialTheme.typography.labelMedium,
                                color = ElectricBlue
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = module.terminalSample,
                            style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                            color = NeonGreen
                        )
                    }
                }

                item {
                    Surface(
                        color = CyberAmber.copy(alpha = 0.1f),
                        border = BorderStroke(1.dp, CyberAmber.copy(alpha = 0.5f)),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Gavel,
                                contentDescription = null,
                                tint = CyberAmber
                            )
                            Column {
                                Text(
                                    text = tr(language, "Ethics & Legal Rule", "Ethical Principle", "नैतिक एवं कानूनी नियम"),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = CyberAmber
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = module.ethicsNote,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                // Quick Knowledge Check Quiz
                item {
                    CyberCard(borderColor = NeonGreen.copy(alpha = 0.5f)) {
                        Text(
                            text = tr(language, "Quick Knowledge Check", "Check Your Understanding", "त्वरित ज्ञान जांच"),
                            style = MaterialTheme.typography.titleMedium,
                            color = NeonGreen
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = module.quiz.question,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        module.quiz.options.forEachIndexed { index, option ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .selectable(
                                        selected = selectedOption == index,
                                        onClick = {
                                            selectedOption = index
                                            quizSubmitted = false
                                        },
                                        role = Role.RadioButton
                                    )
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = selectedOption == index,
                                    onClick = null
                                )
                                Text(
                                    text = option,
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.padding(start = 8.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        GlowActionButton(
                            text = if (isAlreadyCompleted && !quizSubmitted) {
                                tr(language, "Completed ✓ (Re-check Quiz)", "Completed ✓ (Check Quiz)", "पूर्ण ✓ (क्विज़ जांचें)")
                            } else {
                                tr(language, "Submit & Complete Module", "Verify & Complete Module", "सबमिट करें व पूर्ण करें")
                            },
                            enabled = selectedOption != -1,
                            onClick = {
                                quizSubmitted = true
                                val passed = selectedOption == module.quiz.correctIndex
                                if (passed) {
                                    onMarkCompleted(module.id, true)
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("academy_detail_complete_button")
                        )

                        if (quizSubmitted) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = if (quizCorrect) {
                                    "✓ ${module.quiz.explanation}"
                                } else {
                                    tr(
                                        language,
                                        "Dobara sochein! Hint: ${module.quiz.explanation}",
                                        "Not quite — try again! Explanation: ${module.quiz.explanation}",
                                        "फिर से प्रयास करें! स्पष्टीकरण: ${module.quiz.explanation}"
                                    )
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = if (quizCorrect) NeonGreen else CyberCrimson
                            )
                        }
                    }
                }
            }
        }
    }
}
