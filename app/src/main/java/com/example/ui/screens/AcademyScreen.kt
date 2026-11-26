package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.AppLanguage
import com.example.core.tr
import com.example.data.content.AcademyCurriculum
import com.example.data.local.AcademyProgressEntity
import com.example.ui.components.CyberCard
import com.example.ui.components.CyberTopBar
import com.example.ui.theme.CyberAmber
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.NeonGreen

@Composable
fun AcademyScreen(
    language: AppLanguage,
    progressList: List<AcademyProgressEntity>,
    onOpenModule: (String) -> Unit,
    onOpenPracticeLab: () -> Unit,
    onBack: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val modules = remember(language) { AcademyCurriculum.getModules(language) }
    val completedSet = remember(progressList) {
        progressList.filter { it.completed }.map { it.moduleId }.toSet()
    }
    val completedCount = modules.count { it.id in completedSet }

    Column(modifier = modifier.fillMaxSize()) {
        CyberTopBar(
            title = tr(language, "Ethical Hacking Academy", "Ethical Hacking Academy", "एथिकल हैकिंग अकादमी"),
            onBack = onBack
        )

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 780.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_academy_banner_1795684927612),
                            contentDescription = stringResource(R.string.cd_academy_banner),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(155.dp),
                            contentScale = ContentScale.Crop
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(155.dp)
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(Color(0x55050A0E), Color(0xEC050A0E))
                                    )
                                )
                                .padding(16.dp)
                        ) {
                            Column(modifier = Modifier.align(Alignment.BottomStart)) {
                                Text(
                                    text = tr(
                                        language,
                                        "9 Guided Cybersecurity Modules",
                                        "9 Guided Cybersecurity Modules",
                                        "9 साइबर सुरक्षा शिक्षण मॉड्यूल"
                                    ),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "$completedCount / ${modules.size} ${tr(language, "Completed Locally", "Completed", "पूर्ण")}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = NeonGreen
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                LinearProgressIndicator(
                                    progress = { completedCount.toFloat() / modules.size.toFloat() },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(3.dp)),
                                    color = NeonGreen,
                                    trackColor = Color(0xFF1A2833)
                                )
                            }
                        }
                    }
                }

                item {
                    OutlinedButton(
                        onClick = onOpenPracticeLab,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("academy_open_lab_button"),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, CyberAmber.copy(alpha = 0.65f))
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Terminal,
                            contentDescription = null,
                            tint = CyberAmber,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(
                            text = tr(
                                language,
                                "Open Cyber Practice Lab (Simulated Challenges)",
                                "Go to Cyber Practice Lab",
                                "साइबर प्रैक्टिस लैब खोलें"
                            ),
                            color = CyberAmber
                        )
                    }
                }

                items(modules) { module ->
                    val isDone = module.id in completedSet
                    CyberCard(
                        borderColor = if (isDone) NeonGreen.copy(alpha = 0.65f) else ElectricBlue.copy(alpha = 0.4f),
                        onClick = { onOpenModule(module.id) },
                        modifier = Modifier.testTag("academy_module_${module.id}")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                color = (if (isDone) NeonGreen else ElectricBlue).copy(alpha = 0.14f),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.size(44.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    if (isDone) {
                                        Icon(
                                            imageVector = Icons.Filled.CheckCircle,
                                            contentDescription = "Completed",
                                            tint = NeonGreen
                                        )
                                    } else {
                                        Text(
                                            text = "0${module.number}",
                                            style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFamily),
                                            color = ElectricBlue
                                        )
                                    }
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = module.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = module.subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "${module.levelLabel} • ${module.durationMinutes} min",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isDone) NeonGreen else ElectricBlue
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}
