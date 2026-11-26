package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.AppLanguage
import com.example.core.tr
import com.example.data.content.LabDifficulty
import com.example.data.content.PracticeChallenge
import com.example.data.content.ScamAndLabCurriculum
import com.example.data.local.PracticeLabProgressEntity
import com.example.ui.components.CyberCard
import com.example.ui.components.CyberTopBar
import com.example.ui.components.GlowActionButton
import com.example.ui.theme.CyberAmber
import com.example.ui.theme.CyberCrimson
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.NeonGreen

@Composable
fun PracticeLabScreen(
    language: AppLanguage,
    labProgress: List<PracticeLabProgressEntity>,
    onMarkSolved: (String, Int, Int) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val allChallenges = remember(language) { ScamAndLabCurriculum.getPracticeChallenges(language) }
    var selectedLevel by remember { mutableStateOf<LabDifficulty?>(null) }
    val filtered = remember(allChallenges, selectedLevel) {
        if (selectedLevel == null) allChallenges else allChallenges.filter { it.difficulty == selectedLevel }
    }

    val solvedMap = remember(labProgress) { labProgress.associateBy { it.challengeId } }
    val totalXp = remember(labProgress) { labProgress.sumOf { it.xpEarned } }

    var activeChallenge by remember { mutableStateOf<PracticeChallenge?>(null) }
    val hintUsedMap = remember { mutableStateMapOf<String, Boolean>() }

    Column(modifier = modifier.fillMaxSize()) {
        CyberTopBar(
            title = tr(language, "Cyber Practice Lab", "Cyber Practice Lab", "साइबर प्रैक्टिस लैब"),
            onBack = {
                if (activeChallenge != null) {
                    activeChallenge = null
                } else {
                    onBack()
                }
            }
        )

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            if (activeChallenge != null) {
                val challenge = activeChallenge!!
                var selectedIdx by remember(challenge.id) { mutableIntStateOf(-1) }
                var submitted by remember(challenge.id) { mutableStateOf(false) }
                val showHint = hintUsedMap[challenge.id] == true
                val isSolved = solvedMap[challenge.id]?.solved == true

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
                                text = "${challenge.difficulty.name} • ${challenge.category} • +${challenge.xpReward} XP",
                                style = MaterialTheme.typography.labelMedium,
                                color = ElectricBlue
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = challenge.title,
                                style = MaterialTheme.typography.headlineSmall
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = challenge.scenario,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    item {
                        CyberCard(
                            borderColor = NeonGreen.copy(alpha = 0.45f),
                            containerColor = MaterialTheme.colorScheme.surface
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Terminal,
                                    contentDescription = null,
                                    tint = NeonGreen,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "SIMULATED LAB ARTIFACT (SAFE / OFFLINE)",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = NeonGreen
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = challenge.simulatedArtifact,
                                style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    item {
                        CyberCard {
                            Text(
                                text = challenge.question,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            challenge.options.forEachIndexed { idx, opt ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .selectable(
                                            selected = selectedIdx == idx,
                                            onClick = {
                                                selectedIdx = idx
                                                submitted = false
                                            },
                                            role = Role.RadioButton
                                        )
                                        .padding(vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    RadioButton(selected = selectedIdx == idx, onClick = null)
                                    Text(
                                        text = opt,
                                        style = MaterialTheme.typography.bodySmall,
                                        modifier = Modifier.padding(start = 8.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                OutlinedButton(
                                    onClick = { hintUsedMap[challenge.id] = true },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("lab_hint_button"),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Lightbulb,
                                        contentDescription = null,
                                        tint = CyberAmber,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.size(6.dp))
                                    Text(tr(language, "Hint", "Show Hint", "संकेत"))
                                }
                                GlowActionButton(
                                    text = tr(language, "Submit", "Submit Answer", "जांचें"),
                                    enabled = selectedIdx != -1,
                                    onClick = {
                                        submitted = true
                                        if (selectedIdx == challenge.correctIndex) {
                                            onMarkSolved(
                                                challenge.id,
                                                challenge.xpReward,
                                                if (showHint) 1 else 0
                                            )
                                        }
                                    },
                                    modifier = Modifier
                                        .weight(1.2f)
                                        .testTag("lab_submit_answer_button")
                                )
                            }

                            AnimatedVisibility(visible = showHint) {
                                Surface(
                                    color = CyberAmber.copy(alpha = 0.12f),
                                    border = BorderStroke(1.dp, CyberAmber.copy(alpha = 0.45f)),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 10.dp)
                                ) {
                                    Text(
                                        text = "Hint: ${challenge.hint}",
                                        style = MaterialTheme.typography.bodySmall,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }

                            if (submitted) {
                                val correct = selectedIdx == challenge.correctIndex
                                Spacer(modifier = Modifier.height(10.dp))
                                Surface(
                                    color = (if (correct) NeonGreen else CyberCrimson).copy(alpha = 0.12f),
                                    border = BorderStroke(
                                        1.dp,
                                        (if (correct) NeonGreen else CyberCrimson).copy(alpha = 0.6f)
                                    ),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(
                                            text = if (correct) {
                                                tr(
                                                    language,
                                                    "Challenge Solved! (+${challenge.xpReward} XP)",
                                                    "Solved! (+${challenge.xpReward} XP)",
                                                    "सफल! (+${challenge.xpReward} XP)"
                                                )
                                            } else {
                                                tr(language, "Incorrect — Hint dekhein aur phir try karein.", "Not quite right — try again!", "सही नहीं है — फिर से प्रयास करें।")
                                            },
                                            style = MaterialTheme.typography.titleSmall,
                                            color = if (correct) NeonGreen else CyberCrimson
                                        )
                                        if (correct || isSolved) {
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = challenge.explanation,
                                                style = MaterialTheme.typography.bodySmall
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .widthIn(max = 780.dp)
                        .fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        CyberCard(borderColor = CyberAmber.copy(alpha = 0.6f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = tr(
                                            language,
                                            "Simulated Defense Sandbox",
                                            "Safe Cybersecurity Sandbox",
                                            "सुरक्षित सिमुलेशन लैब"
                                        ),
                                        style = MaterialTheme.typography.titleMedium,
                                        color = CyberAmber
                                    )
                                    Text(
                                        text = tr(
                                            language,
                                            "Offline simulations — koi real system attack nahi hota.",
                                            "100% simulated defensive challenges — never attacks real systems.",
                                            "पूरी तरह से सुरक्षित सिमुलेशन — किसी वास्तविक सिस्टम पर हमला नहीं।"
                                        ),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Surface(
                                    color = NeonGreen.copy(alpha = 0.14f),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = "$totalXp XP",
                                        style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMonoFamily),
                                        color = NeonGreen,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilterChip(
                                selected = selectedLevel == null,
                                onClick = { selectedLevel = null },
                                label = { Text(tr(language, "All", "All", "सभी")) }
                            )
                            FilterChip(
                                selected = selectedLevel == LabDifficulty.BEGINNER,
                                onClick = { selectedLevel = LabDifficulty.BEGINNER },
                                label = { Text(tr(language, "Beginner", "Beginner", "शुरुआती")) }
                            )
                            FilterChip(
                                selected = selectedLevel == LabDifficulty.INTERMEDIATE,
                                onClick = { selectedLevel = LabDifficulty.INTERMEDIATE },
                                label = { Text(tr(language, "Intermediate", "Intermediate", "मध्यम")) }
                            )
                            FilterChip(
                                selected = selectedLevel == LabDifficulty.ADVANCED,
                                onClick = { selectedLevel = LabDifficulty.ADVANCED },
                                label = { Text(tr(language, "Advanced", "Advanced", "उन्नत")) }
                            )
                        }
                    }

                    items(filtered) { challenge ->
                        val solved = solvedMap[challenge.id]?.solved == true
                        val diffColor = when (challenge.difficulty) {
                            LabDifficulty.BEGINNER -> NeonGreen
                            LabDifficulty.INTERMEDIATE -> ElectricBlue
                            LabDifficulty.ADVANCED -> CyberAmber
                        }
                        CyberCard(
                            borderColor = if (solved) NeonGreen.copy(alpha = 0.7f) else diffColor.copy(alpha = 0.45f),
                            onClick = { activeChallenge = challenge },
                            modifier = Modifier.testTag("lab_challenge_${challenge.id}")
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = diffColor.copy(alpha = 0.14f),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = "${challenge.difficulty.name} • ${challenge.category}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = diffColor,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                                if (solved) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.CheckCircle,
                                            contentDescription = "Solved",
                                            tint = NeonGreen,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = "SOLVED",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = NeonGreen,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                } else {
                                    Text(
                                        text = "+${challenge.xpReward} XP",
                                        style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily),
                                        color = CyberAmber
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = challenge.title,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = challenge.scenario,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2
                            )
                        }
                    }
                }
            }
        }
    }
}
