package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.core.AppLanguage
import com.example.core.tr
import com.example.ui.components.CyberCard
import com.example.ui.components.CyberTopBar
import com.example.ui.navigation.Routes
import com.example.ui.theme.CyberAmber
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.NeonGreen

private data class SecurityToolEntry(
    val route: String,
    val title: String,
    val description: String,
    val icon: ImageVector,
    val accent: Color
)

@Composable
fun ToolsHubScreen(
    language: AppLanguage,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val tools = listOf(
        SecurityToolEntry(
            route = Routes.LINK_CHECKER,
            title = tr(language, "Link Safety Checker", "Link Safety Checker", "लिंक सुरक्षा जांच"),
            description = tr(
                language,
                "Paste URL to inspect HTTPS, typosquatting, shorteners & phishing patterns.",
                "Inspect HTTPS availability and heuristic phishing indicators before opening links.",
                "खोलने से पहले HTTPS और फ़िशिंग संकेतों की जांच करें।"
            ),
            icon = Icons.Filled.Link,
            accent = NeonGreen
        ),
        SecurityToolEntry(
            route = Routes.QR_SCANNER,
            title = tr(language, "Safe QR Scanner", "Safe QR Scanner", "सुरक्षित QR स्कैनर"),
            description = tr(
                language,
                "Camera se QR scan karein aur open karne se pehle destination URL check karein.",
                "Scan QR codes with camera permission and inspect destination URLs before visiting.",
                "कैमरा अनुमति से QR स्कैन करें और खोलने से पहले URL जांचें।"
            ),
            icon = Icons.Filled.QrCodeScanner,
            accent = ElectricBlue
        ),
        SecurityToolEntry(
            route = Routes.SCAM_AWARENESS,
            title = tr(language, "Scam Awareness Guide", "Scam Awareness Guide", "स्कैम जागरूकता गाइड"),
            description = tr(
                language,
                "Phishing, fake login pages, UPI scams aur red-flag SMS examples seekhein.",
                "Learn how phishing, fake logins, and payment frauds operate with real examples.",
                "फ़िशिंग, नकली लॉगिन और ऑनलाइन भुगतान ठगी से बचना सीखें।"
            ),
            icon = Icons.Filled.WarningAmber,
            accent = CyberAmber
        ),
        SecurityToolEntry(
            route = Routes.IP_INFO,
            title = tr(language, "IP Information & Privacy", "IP Information & Privacy", "IP जानकारी व निजता"),
            description = tr(
                language,
                "Public vs Private IP, approximate IP location aur GPS ka farq samjhein.",
                "Inspect local private IPs and compare IP-based geolocation with GPS.",
                "पब्लिक बनाम प्राइवेट IP और GPS के अंतर को समझें।"
            ),
            icon = Icons.Filled.Public,
            accent = ElectricBlue
        ),
        SecurityToolEntry(
            route = Routes.LOCATION_DEMO,
            title = tr(language, "Location Privacy Demo", "Location Privacy Demo", "लोकेशन प्राइवेसी डेमो"),
            description = tr(
                language,
                "Consent notice ke saath live location permission aur stop-sharing test karein.",
                "Interactive consent-first location sharing demo with instant stop control.",
                "सहमति-आधारित लोकेशन डेमो और तुरंत बंद करने का विकल्प।"
            ),
            icon = Icons.Filled.MyLocation,
            accent = NeonGreen
        )
    )

    Column(modifier = modifier.fillMaxSize()) {
        CyberTopBar(title = tr(language, "Security Tools", "Security Tools", "सुरक्षा टूल्स"))
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(tools) { tool ->
                    CyberCard(
                        borderColor = tool.accent.copy(alpha = 0.5f),
                        onClick = { onNavigate(tool.route) },
                        modifier = Modifier.testTag("tools_hub_${tool.route}")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Surface(
                                color = tool.accent.copy(alpha = 0.14f),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.size(48.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = tool.icon,
                                        contentDescription = tool.title,
                                        tint = tool.accent,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = tool.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = tool.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = null,
                                tint = tool.accent
                            )
                        }
                    }
                }
            }
        }
    }
}
