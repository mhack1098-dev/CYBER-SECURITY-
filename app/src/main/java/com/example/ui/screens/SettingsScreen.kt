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
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.example.ui.components.CyberCard
import com.example.ui.components.CyberTopBar
import com.example.ui.components.DeveloperCreditCard
import com.example.ui.theme.CyberCrimson
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.NeonGreen

@Composable
fun SettingsScreen(
    language: AppLanguage,
    darkTheme: Boolean,
    onSelectLanguage: (AppLanguage) -> Unit,
    onToggleDarkTheme: (Boolean) -> Unit,
    onOpenAboutUs: () -> Unit,
    onClearAppData: () -> Unit,
    onBack: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var showPrivacyDialog by remember { mutableStateOf(false) }
    var showClearDataDialog by remember { mutableStateOf(false) }

    if (showPrivacyDialog) {
        AlertDialog(
            onDismissRequest = { showPrivacyDialog = false },
            title = { Text(tr(language, "Privacy Policy", "Privacy Policy", "गोपनीयता नीति")) },
            text = {
                Text(
                    tr(
                        language,
                        "1. Local Storage: Aapki Academy progress, Practice Lab XP aur settings sirf aapke device par Room/DataStore mein save hoti hain.\n\n2. Permissions: Camera permission sirf QR Scanner chalane par, aur Coarse Location sirf Location Privacy Demo mein aapke explicit consent ke baad li jaati hai.\n\n3. IP Information: Koi hidden IP tracking nahi hoti. Public IP lookup sirf user-consented button dabane par chalta hai.\n\n4. AI Assistant: Jab aap AI chat message bhejte hain, woh Gemini via Firebase AI Logic par safely process hota hai bina kisi hardcoded API key ke.",
                        "1. Local Storage: Educational progress, lab scores, and preferences remain locally on your device.\n\n2. Permissions: Camera is requested only when scanning QR codes, and Coarse Location only during the explicit consent Location Demo.\n\n3. IP Info: Zero silent tracking; optional public IP lookup runs only on user tap.\n\n4. AI Cyber Assistant: Chat prompts are processed securely via Firebase AI Logic with no embedded API keys.",
                        "1. स्थानीय संग्रहण: आपकी शैक्षिक प्रगति केवल आपके डिवाइस पर सहेजी जाती है।\n2. अनुमतियाँ: कैमरा केवल QR स्कैन के समय और लोकेशन केवल सहमति डेमो के दौरान उपयोग होती है।\n3. कोई गुप्त ट्रैकिंग नहीं।"
                    ),
                    style = MaterialTheme.typography.bodySmall
                )
            },
            confirmButton = {
                TextButton(onClick = { showPrivacyDialog = false }) {
                    Text(tr(language, "Close", "Close", "बंद करें"))
                }
            }
        )
    }

    if (showClearDataDialog) {
        AlertDialog(
            onDismissRequest = { showClearDataDialog = false },
            title = { Text(tr(language, "Clear App Data?", "Clear Local App Data?", "ऐप डेटा साफ़ करें?")) },
            text = {
                Text(
                    tr(
                        language,
                        "Isse aapki Academy completion, Practice Lab XP, recent URL checks, AI chat history aur saved preferences delete ho jayenge.",
                        "This will permanently erase your local Academy progress, Practice Lab XP, scan history, AI chat messages, and preferences.",
                        "इससे आपकी अकादमी प्रगति, प्रैक्टिस लैब XP, स्कैन इतिहास और चैट इतिहास हट जाएगा।"
                    )
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showClearDataDialog = false
                        onClearAppData()
                    },
                    modifier = Modifier.testTag("settings_confirm_clear_data")
                ) {
                    Text(
                        text = tr(language, "Clear Data", "Clear Everything", "डेटा साफ़ करें"),
                        color = CyberCrimson
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearDataDialog = false }) {
                    Text(tr(language, "Cancel", "Cancel", "रद्द करें"))
                }
            }
        )
    }

    Column(modifier = modifier.fillMaxSize()) {
        CyberTopBar(
            title = tr(language, "Settings", "Settings", "सेटिंग्स"),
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
                // Language Selector (Hindi + English / Hinglish)
                item {
                    CyberCard(borderColor = ElectricBlue.copy(alpha = 0.5f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Language,
                                contentDescription = null,
                                tint = ElectricBlue
                            )
                            Text(
                                text = tr(language, "App Language (Hindi + English)", "Language", "भाषा चुनें"),
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        AppLanguage.entries.forEach { option ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .selectable(
                                        selected = language == option,
                                        onClick = { onSelectLanguage(option) },
                                        role = Role.RadioButton
                                    )
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(selected = language == option, onClick = null)
                                Text(
                                    text = option.displayLabel,
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(start = 8.dp)
                                )
                            }
                        }
                    }
                }

                // Dark Theme Toggle
                item {
                    CyberCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.DarkMode,
                                    contentDescription = null,
                                    tint = NeonGreen
                                )
                                Column {
                                    Text(
                                        text = tr(language, "Cyber Dark Theme", "Dark Theme", "डार्क थीम"),
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Text(
                                        text = tr(
                                            language,
                                            "Premium black & neon defense look",
                                            "Obsidian black with neon green & blue accents",
                                            "प्रीमियम ब्लैक और नियॉन थीम"
                                        ),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Switch(
                                checked = darkTheme,
                                onCheckedChange = onToggleDarkTheme,
                                modifier = Modifier.testTag("settings_dark_theme_switch")
                            )
                        }
                    }
                }

                // Privacy Policy & About Us
                item {
                    CyberCard(
                        onClick = { showPrivacyDialog = true },
                        modifier = Modifier.testTag("settings_privacy_policy_card")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.PrivacyTip,
                                    contentDescription = null,
                                    tint = ElectricBlue
                                )
                                Text(
                                    text = tr(language, "Privacy Policy", "Privacy Policy", "गोपनीयता नीति"),
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = null
                            )
                        }
                    }
                }

                // Mandatory About Developer Card in Settings
                item {
                    DeveloperCreditCard(
                        modifier = Modifier.testTag("settings_developer_card")
                    )
                }

                item {
                    CyberCard(
                        onClick = onOpenAboutUs,
                        modifier = Modifier.testTag("settings_about_us_card")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Info,
                                    contentDescription = null,
                                    tint = NeonGreen
                                )
                                Column {
                                    Text(
                                        text = tr(language, "About Cyber Suraksha", "About Developer & App", "ऐप और डेवलपर के बारे में"),
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Text(
                                        text = "CYBER SURAKSHA • Version 1.0",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = null
                            )
                        }
                    }
                }

                // Clear App Data Option
                item {
                    OutlinedButton(
                        onClick = { showClearDataDialog = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("settings_clear_data_button"),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, CyberCrimson.copy(alpha = 0.7f))
                    ) {
                        Icon(
                            imageVector = Icons.Filled.DeleteForever,
                            contentDescription = null,
                            tint = CyberCrimson,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(
                            text = tr(language, "Clear App Data", "Clear Local App Data", "ऐप डेटा साफ़ करें"),
                            color = CyberCrimson
                        )
                    }
                }
            }
        }
    }
}
