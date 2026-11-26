package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.AppLanguage
import com.example.core.tr
import com.example.ui.components.AnimatedCyberShieldLogo
import com.example.ui.components.CyberCard
import com.example.ui.components.CyberTopBar
import com.example.ui.components.DeveloperCreditCard
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.NeonGreen

@Composable
fun AboutUsScreen(
    language: AppLanguage,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        CyberTopBar(
            title = tr(language, "About Us", "About Us", "हमारे बारे में"),
            onBack = onBack
        )

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    CyberCard(borderColor = NeonGreen.copy(alpha = 0.6f)) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        ) {
                            AnimatedCyberShieldLogo(size = 84.dp)
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "CYBER SURAKSHA",
                                style = MaterialTheme.typography.headlineMedium,
                                color = NeonGreen,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = stringResource(R.string.app_tagline),
                                style = MaterialTheme.typography.bodyMedium,
                                color = ElectricBlue
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = stringResource(R.string.app_version_label),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Mandatory Prominent Developer Credit on About Us
                item {
                    DeveloperCreditCard(
                        modifier = Modifier.testTag("about_developer_card")
                    )
                }

                item {
                    CyberCard {
                        Text(
                            text = tr(language, "Purpose & Mission", "Purpose & Mission", "उद्देश्य और मिशन"),
                            style = MaterialTheme.typography.titleMedium,
                            color = ElectricBlue
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = tr(
                                language,
                                "CYBER SURAKSHA ka uddeshya har smartphone user ko simple Hinglish aur English mein cybersecurity education aur digital safety tools dena hai — taaki log phishing, fake login pages, UPI scams aur unsafe QR links se apna bachav khud kar sakein.",
                                "CYBER SURAKSHA is built for cybersecurity education and digital safety. It empowers everyday users with link inspection heuristics, scam awareness, consent-first privacy demos, and structured ethical hacking fundamentals.",
                                "CYBER SURAKSHA का उद्देश्य प्रत्येक उपयोगकर्ता को सरल भाषा में साइबर सुरक्षा शिक्षा और डिजिटल सुरक्षा उपकरण प्रदान करना है।"
                            ),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                item {
                    CyberCard(borderColor = ElectricBlue.copy(alpha = 0.45f)) {
                        Text(
                            text = tr(language, "Ethical & Privacy Commitment", "Ethical & Privacy Pledge", "नैतिक एवं गोपनीयता प्रतिज्ञा"),
                            style = MaterialTheme.typography.titleMedium,
                            color = NeonGreen
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = tr(
                                language,
                                "• Koi hidden tracking ya background IP collection nahi.\n• Aapki learning progress sirf aapke device par locally save hoti hai.\n• Koi unauthorized access ya real system attack tool shamil nahi hai.\n• Heuristic link checks educational guidance dete hain aur kisi site ke 100% safe hone ka jhootha dawa nahi karte.",
                                "• Zero hidden tracking or silent IP collection.\n• Learning progress stays locally on your device.\n• Strictly educational and defensive — no unauthorized access tools.\n• Honest heuristic warnings without fake safety guarantees.",
                                "• कोई गुप्त ट्रैकिंग नहीं।\n• आपकी सीखने की प्रगति केवल आपके डिवाइस पर सहेजी जाती है।\n• केवल शैक्षिक और सुरक्षात्मक उपयोग के लिए निर्मित।"
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
