package com.example.ui.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ContentPaste
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AssistChip
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.core.AppLanguage
import com.example.core.UrlAnalysisResult
import com.example.core.tr
import com.example.data.local.ScanHistoryEntity
import com.example.ui.components.CyberCard
import com.example.ui.components.CyberTopBar
import com.example.ui.components.GlowActionButton
import com.example.ui.components.UrlRiskResultCard
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.JetBrainsMonoFamily

@Composable
fun LinkCheckerScreen(
    language: AppLanguage,
    urlInput: String,
    isAnalyzing: Boolean,
    analysisResult: UrlAnalysisResult?,
    recentScans: List<ScanHistoryEntity>,
    onUrlChange: (String) -> Unit,
    onAnalyze: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val clipboard = LocalClipboardManager.current
    val sampleUrls = listOf(
        "https://cybercrime.gov.in" to tr(language, "Official Site", "Official Site", "आधिकारिक साइट"),
        "http://sbi-kyc-update.verify-login.xyz/otp" to tr(language, "Phishing Test", "Phishing Test", "फ़िशिंग उदाहरण"),
        "https://google.com@login-bonus.tk/claim" to tr(language, "'@' Trick Test", "'@' Trick Test", "'@' जाल उदाहरण"),
        "https://bit.ly/demo-offer" to tr(language, "Shortener Test", "Shortener Test", "शॉर्ट लिंक")
    )

    Column(modifier = modifier.fillMaxSize()) {
        CyberTopBar(
            title = tr(language, "Link Safety Checker", "Link Safety Checker", "लिंक सुरक्षा जांच"),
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
                    CyberCard {
                        Text(
                            text = tr(
                                language,
                                "Website URL Paste Karein",
                                "Paste a Website URL to Inspect",
                                "जांचने के लिए वेबसाइट URL पेस्ट करें"
                            ),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = tr(
                                language,
                                "Yeh tool HTTPS status, domain spoofing, suspicious TLDs aur phishing patterns local device par check karta hai.",
                                "Analyzes HTTPS availability, domain spoofing, suspicious TLDs, and phishing patterns locally on your device.",
                                "यह टूल आपके डिवाइस पर ही HTTPS, नकली डोमेन और संदिग्ध पैटर्न की जांच करता है।"
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        OutlinedTextField(
                            value = urlInput,
                            onValueChange = onUrlChange,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("link_checker_url_input"),
                            label = { Text("https://example.com") },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            trailingIcon = {
                                if (urlInput.isNotEmpty()) {
                                    IconButton(onClick = { onUrlChange("") }) {
                                        Icon(
                                            imageVector = Icons.Filled.Clear,
                                            contentDescription = "Clear URL"
                                        )
                                    }
                                }
                            }
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    clipboard.getText()?.text?.let { pasted ->
                                        onUrlChange(pasted.trim())
                                    }
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("link_checker_paste_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ContentPaste,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.size(6.dp))
                                Text(tr(language, "Paste", "Paste", "पेस्ट"))
                            }
                            GlowActionButton(
                                text = tr(language, "Analyze Link", "Analyze Link", "जांच करें"),
                                icon = Icons.Filled.Search,
                                onClick = { onAnalyze(urlInput) },
                                enabled = !isAnalyzing,
                                modifier = Modifier
                                    .weight(1.4f)
                                    .testTag("link_checker_analyze_button")
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = tr(language, "Quick Test Samples:", "Quick Test Samples:", "त्वरित परीक्षण उदाहरण:"),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            sampleUrls.forEach { (url, label) ->
                                AssistChip(
                                    onClick = { onAnalyze(url) },
                                    label = { Text(label) }
                                )
                            }
                        }
                    }
                }

                if (isAnalyzing) {
                    item {
                        CyberCard {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                CircularProgressIndicator(modifier = Modifier.size(24.dp))
                                Text(
                                    text = tr(
                                        language,
                                        "URL patterns aur HTTPS verify ho rahe hain...",
                                        "Inspecting URL structure and heuristic patterns...",
                                        "URL पैटर्न और HTTPS की जांच हो रही है..."
                                    ),
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }

                if (!isAnalyzing && analysisResult != null) {
                    item {
                        UrlRiskResultCard(result = analysisResult)
                    }
                }

                if (recentScans.isNotEmpty()) {
                    item {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(top = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.History,
                                contentDescription = null,
                                tint = ElectricBlue,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = tr(language, "Recent Local Checks", "Recent Local Checks", "हाल की स्थानीय जांच"),
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }
                    items(recentScans.take(5)) { scan ->
                        CyberCard(onClick = { onAnalyze(scan.url) }) {
                            Text(
                                text = scan.url,
                                style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${scan.source} • ${scan.riskLevel}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}
