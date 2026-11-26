package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.AppLanguage
import com.example.core.tr
import com.example.ui.components.AnimatedCyberShieldLogo
import com.example.ui.components.CyberCard
import com.example.ui.components.DeveloperCreditCard
import com.example.ui.navigation.Routes
import com.example.ui.theme.CyberAmber
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.NeonGreen

private data class HomeFeatureTile(
    val route: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val accent: Color,
    val tag: String
)

@Composable
fun HomeScreen(
    language: AppLanguage,
    completedModulesCount: Int,
    totalModulesCount: Int,
    solvedChallengesCount: Int,
    totalChallengesCount: Int,
    totalXp: Int,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary

    val features = remember(language) {
        listOf(
            HomeFeatureTile(
                route = Routes.LINK_CHECKER,
                title = tr(language, "Link Safety Checker", "Link Safety Checker", "लिंक सुरक्षा जांच"),
                subtitle = tr(language, "HTTPS & phishing URL risk check", "Check HTTPS & suspicious URL patterns", "HTTPS और फ़िशिंग लिंक जांचें"),
                icon = Icons.Filled.Link,
                accent = NeonGreen,
                tag = "home_card_link_checker"
            ),
            HomeFeatureTile(
                route = Routes.SCAM_AWARENESS,
                title = tr(language, "Scam Awareness", "Scam Awareness", "स्कैम जागरूकता"),
                subtitle = tr(language, "Phishing, fake login & UPI fraud", "Phishing, fake logins & payment scams", "फ़िशिंग, नकली लॉगिन व UPI ठगी"),
                icon = Icons.Filled.WarningAmber,
                accent = CyberAmber,
                tag = "home_card_scam_awareness"
            ),
            HomeFeatureTile(
                route = Routes.QR_SCANNER,
                title = tr(language, "QR Scanner", "QR Scanner", "QR स्कैनर"),
                subtitle = tr(language, "Scan & inspect URL before opening", "Preview & inspect QR URLs safely", "खोलने से पहले QR लिंक जांचें"),
                icon = Icons.Filled.QrCodeScanner,
                accent = ElectricBlue,
                tag = "home_card_qr_scanner"
            ),
            HomeFeatureTile(
                route = Routes.IP_INFO,
                title = tr(language, "IP Information", "IP Information", "IP जानकारी"),
                subtitle = tr(language, "Public vs private IP & GPS diff", "Public vs private IP & geolocation", "पब्लिक बनाम प्राइवेट IP व लोकेशन"),
                icon = Icons.Filled.Public,
                accent = ElectricBlue,
                tag = "home_card_ip_info"
            ),
            HomeFeatureTile(
                route = Routes.LOCATION_DEMO,
                title = tr(language, "Location Privacy Demo", "Location Privacy Demo", "लोकेशन प्राइवेसी डेमो"),
                subtitle = tr(language, "Consent-first location sharing demo", "Consent-first live permission demo", "सहमति-आधारित लोकेशन डेमो"),
                icon = Icons.Filled.MyLocation,
                accent = NeonGreen,
                tag = "home_card_location_demo"
            ),
            HomeFeatureTile(
                route = Routes.ACADEMY,
                title = tr(language, "Ethical Hacking Academy", "Ethical Hacking Academy", "एथिकल हैकिंग अकादमी"),
                subtitle = tr(language, "9 guided cybersecurity modules", "9 structured security modules", "9 साइबर सुरक्षा मॉड्यूल"),
                icon = Icons.Filled.School,
                accent = NeonGreen,
                tag = "home_card_academy"
            ),
            HomeFeatureTile(
                route = Routes.PRACTICE_LAB,
                title = tr(language, "Cyber Practice Lab", "Cyber Practice Lab", "साइबर प्रैक्टिस लैब"),
                subtitle = tr(language, "Beginner to Advanced simulations", "Safe simulated defense challenges", "सुरक्षित सिमुलेशन चुनौतियाँ"),
                icon = Icons.Filled.Terminal,
                accent = CyberAmber,
                tag = "home_card_practice_lab"
            ),
            HomeFeatureTile(
                route = Routes.AI_ASSISTANT,
                title = tr(language, "AI Cyber Assistant", "AI Cyber Assistant", "AI साइबर सहायक"),
                subtitle = tr(language, "Ask doubts in simple Hinglish", "Gemini-powered security mentor", "सरल हिंग्लिश में सवाल पूछें"),
                icon = Icons.Filled.AutoAwesome,
                accent = ElectricBlue,
                tag = "home_card_ai_assistant"
            )
        )
    }

    BoxWithConstraints(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        val isWide = maxWidth >= 640.dp
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 920.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Top Header Row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        AnimatedCyberShieldLogo(size = 46.dp)
                        Column {
                            Text(
                                text = "CYBER SURAKSHA",
                                style = MaterialTheme.typography.titleLarge,
                                color = primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = stringResource(R.string.app_tagline),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    Row {
                        IconButton(
                            onClick = { onNavigate(Routes.ABOUT_US) },
                            modifier = Modifier.testTag("home_about_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Info,
                                contentDescription = stringResource(R.string.cd_about),
                                tint = secondary
                            )
                        }
                        IconButton(
                            onClick = { onNavigate(Routes.SETTINGS) },
                            modifier = Modifier.testTag("home_settings_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Settings,
                                contentDescription = stringResource(R.string.cd_settings),
                                tint = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }
                }
            }

            // Hero Command Banner
            item {
                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn() + slideInVertically(initialOffsetY = { 24 })
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(22.dp))
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_cyber_hero_banner_1795684909925),
                            contentDescription = stringResource(R.string.cd_hero_banner),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(186.dp),
                            contentScale = ContentScale.Crop
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(186.dp)
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            Color(0x88050A0E),
                                            Color(0xEA050A0E)
                                        )
                                    )
                                )
                                .padding(18.dp)
                        ) {
                            Column(
                                modifier = Modifier.align(Alignment.BottomStart),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Surface(
                                    color = primary.copy(alpha = 0.16f),
                                    border = BorderStroke(1.dp, primary.copy(alpha = 0.55f)),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = "DEFENSE HUD • ZERO HIDDEN TRACKING",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = primary,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                                Text(
                                    text = tr(
                                        language,
                                        "Welcome to CYBER SURAKSHA",
                                        "Welcome to CYBER SURAKSHA",
                                        "CYBER SURAKSHA में आपका स्वागत है"
                                    ),
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = tr(
                                        language,
                                        "Link check, QR safety, scam defense & ethical hacking — sab ek jagah.",
                                        "Verify links, inspect QR codes, stop scams & master ethical cybersecurity.",
                                        "लिंक जांच, QR सुरक्षा, स्कैम बचाव और एथिकल साइबर सुरक्षा सीखें।"
                                    ),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFD2E4EC)
                                )
                            }
                        }
                    }
                }
            }

            // Progress Telemetry HUD Card
            item {
                val academyFraction = if (totalModulesCount > 0) {
                    completedModulesCount.toFloat() / totalModulesCount.toFloat()
                } else 0f
                CyberCard(
                    borderColor = secondary.copy(alpha = 0.55f)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = tr(language, "LEARNING TELEMETRY", "LEARNING TELEMETRY", "सीखने की प्रगति"),
                                style = MaterialTheme.typography.labelMedium,
                                color = secondary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "$completedModulesCount / $totalModulesCount ${tr(language, "Modules", "Modules", "मॉड्यूल")}  •  $solvedChallengesCount / $totalChallengesCount ${tr(language, "Labs", "Labs", "लैब्स")}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Surface(
                            color = primary.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, primary.copy(alpha = 0.5f))
                        ) {
                            Text(
                                text = "$totalXp XP",
                                style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMonoFamily),
                                color = primary,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    LinearProgressIndicator(
                        progress = { academyFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = primary,
                        trackColor = MaterialTheme.colorScheme.surface
                    )
                }
            }

            // Section Title
            item {
                Text(
                    text = tr(language, "SECURITY COMMAND MODULES", "SECURITY COMMAND MODULES", "सुरक्षा कमांड मॉड्यूल"),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            // Responsive 2-column grid (or 3-column on wide tablet)
            val columns = if (isWide) 3 else 2
            val chunked = features.chunked(columns)
            items(chunked.size) { rowIndex ->
                val rowItems = chunked[rowIndex]
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { item ->
                        CyberCard(
                            modifier = Modifier
                                .weight(1f)
                                .testTag(item.tag),
                            borderColor = item.accent.copy(alpha = 0.45f),
                            onClick = { onNavigate(item.route) }
                        ) {
                            Surface(
                                color = item.accent.copy(alpha = 0.14f),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.size(42.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = item.icon,
                                        contentDescription = item.title,
                                        tint = item.accent,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 2,
                                minLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = item.subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                minLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    repeat(columns - rowItems.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }

            // Mandatory Home Screen Developer Footer
            item {
                Spacer(modifier = Modifier.height(4.dp))
                DeveloperCreditCard(
                    modifier = Modifier.testTag("home_developer_footer")
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}
