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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.GpsFixed
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.core.AppLanguage
import com.example.core.tr
import com.example.data.repository.LocalNetworkInterfaceInfo
import com.example.ui.components.CyberCard
import com.example.ui.components.CyberTopBar
import com.example.ui.components.GlowActionButton
import com.example.ui.theme.CyberAmber
import com.example.ui.theme.CyberCrimson
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.NeonGreen
import com.example.ui.viewmodel.PublicIpUiState

@Composable
fun IpInfoScreen(
    language: AppLanguage,
    localInterfaces: List<LocalNetworkInterfaceInfo>,
    publicIpState: PublicIpUiState,
    onRefreshLocal: () -> Unit,
    onLookupPublicIp: () -> Unit,
    onClearPublicIp: () -> Unit,
    onOpenLocationDemo: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        CyberTopBar(
            title = tr(language, "IP Information", "IP Information", "IP जानकारी"),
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
                // Zero-Tracking Pledge Banner
                item {
                    CyberCard(
                        borderColor = NeonGreen.copy(alpha = 0.6f),
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.25f)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Lock,
                                contentDescription = null,
                                tint = NeonGreen
                            )
                            Text(
                                text = tr(
                                    language,
                                    "Zero Secret IP Collection",
                                    "Privacy Pledge: No Secret IP Collection",
                                    "गोपनीयता वादा: कोई गुप्त IP संग्रह नहीं"
                                ),
                                style = MaterialTheme.typography.titleSmall,
                                color = NeonGreen
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = tr(
                                language,
                                "Cyber Suraksha kabhi bhi background mein aapka IP address collect ya server par save nahi karta. Public IP lookup sirf tab hota hai jab aap khud niche consent button dabate hain.",
                                "Cyber Suraksha never silently collects or logs your IP address. Public IP lookup runs only if you explicitly press the consented button below.",
                                "Cyber Suraksha कभी भी गुप्त रूप से आपका IP पता एकत्र नहीं करता। पब्लिक IP जांच केवल आपकी सहमति से बटन दबाने पर होती है।"
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                // On-device Private / Local IP Card
                item {
                    CyberCard(borderColor = ElectricBlue.copy(alpha = 0.5f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Devices,
                                    contentDescription = null,
                                    tint = ElectricBlue
                                )
                                Text(
                                    text = tr(
                                        language,
                                        "On-Device Local Network IPs",
                                        "Local Device Network Interfaces",
                                        "डिवाइस का लोकल (प्राइवेट) IP"
                                    ),
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }
                            IconButton(onClick = onRefreshLocal) {
                                Icon(
                                    imageVector = Icons.Filled.Refresh,
                                    contentDescription = "Refresh local interfaces",
                                    tint = ElectricBlue
                                )
                            }
                        }
                        Text(
                            text = tr(
                                language,
                                "Yeh addresses seedha aapke phone ke network interface se padhe gaye hain (zero internet call).",
                                "Read directly from your device's network interfaces with zero external network requests.",
                                "यह जानकारी बिना किसी इंटरनेट कॉल के सीधे आपके डिवाइस से पढ़ी गई है।"
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        if (localInterfaces.isEmpty()) {
                            Text(
                                text = tr(
                                    language,
                                    "Koi active Wi-Fi/Cellular local IP interface nahi mila.",
                                    "No active non-loopback local interfaces detected.",
                                    "कोई सक्रिय लोकल नेटवर्क इंटरफ़ेस नहीं मिला।"
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                color = CyberAmber
                            )
                        } else {
                            localInterfaces.forEach { iface ->
                                Surface(
                                    color = MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(10.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = iface.ipAddress,
                                                style = MaterialTheme.typography.bodyMedium.copy(fontFamily = JetBrainsMonoFamily),
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Text(
                                                text = "${iface.interfaceName} • ${if (iface.isIpv6) "IPv6" else "IPv4"}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Surface(
                                            color = (if (iface.isPrivateRange) NeonGreen else ElectricBlue).copy(alpha = 0.14f),
                                            shape = RoundedCornerShape(6.dp)
                                        ) {
                                            Text(
                                                text = if (iface.isPrivateRange) "PRIVATE" else "GLOBAL",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = if (iface.isPrivateRange) NeonGreen else ElectricBlue,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Consented Optional Public IP Lookup Card
                item {
                    CyberCard(borderColor = CyberAmber.copy(alpha = 0.5f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Public,
                                contentDescription = null,
                                tint = CyberAmber
                            )
                            Text(
                                text = tr(
                                    language,
                                    "Optional Consented Public IP Demo",
                                    "Optional Consented Public IP Lookup",
                                    "वैकल्पिक पब्लिक IP जांच (सहमति के बाद)"
                                ),
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = tr(
                                language,
                                "Agar aap dekhna chahte hain ki websites aapka public IP aur approx city kaise dekhti hain, tabhi niche button dabayein (queries ipwho.is once, nothing is stored on our servers).",
                                "Press below only if you wish to query ipwho.is once to see how websites observe your public IP and approximate city. Nothing is saved remotely.",
                                "यदि आप देखना चाहते हैं कि वेबसाइट्स को आपका पब्लिक IP व अनुमानित शहर कैसे दिखता है, तो नीचे बटन दबाएं।"
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        when (publicIpState) {
                            PublicIpUiState.Idle -> {
                                GlowActionButton(
                                    text = tr(
                                        language,
                                        "Check My Public IP (With Consent)",
                                        "Check Public IP (Consented)",
                                        "मेरा पब्लिक IP देखें"
                                    ),
                                    icon = Icons.Filled.Public,
                                    onClick = onLookupPublicIp,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("ip_info_consented_lookup_button")
                                )
                            }
                            PublicIpUiState.Loading -> {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    CircularProgressIndicator(modifier = Modifier.size(22.dp))
                                    Text(tr(language, "Fetching public IP info...", "Looking up public IP...", "पब्लिक IP जानकारी प्राप्त हो रही है..."))
                                }
                            }
                            is PublicIpUiState.Success -> {
                                val info = publicIpState.info
                                Surface(
                                    color = MaterialTheme.colorScheme.surface,
                                    border = BorderStroke(1.dp, NeonGreen.copy(alpha = 0.5f)),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = "Public IP: ${info.publicIp}",
                                            style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFamily),
                                            color = NeonGreen
                                        )
                                        Text(
                                            text = "Approx. IP Location: ${info.city}, ${info.region}, ${info.country}",
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                        Text(
                                            text = "ISP / Network: ${info.isp}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        if (info.approximateLat != null && info.approximateLon != null) {
                                            Text(
                                                text = "Approx. ISP Coordinates: ${"%.3f".format(info.approximateLat)}, ${"%.3f".format(info.approximateLon)} (City/Gateway level only)",
                                                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                                color = ElectricBlue
                                            )
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                OutlinedButton(
                                    onClick = onClearPublicIp,
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(tr(language, "Clear Public IP Result", "Hide Result", "परिणाम हटाएं"))
                                }
                            }
                            is PublicIpUiState.Error -> {
                                Text(
                                    text = publicIpState.message,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = CyberCrimson
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedButton(
                                    onClick = onLookupPublicIp,
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(tr(language, "Retry", "Retry", "पुनः प्रयास करें"))
                                }
                            }
                        }
                    }
                }

                // Educational Cards: Public vs Private IP & IP Location vs GPS
                item {
                    CyberCard {
                        Text(
                            text = tr(
                                language,
                                "Public IP vs Private IP",
                                "Public IP vs Private IP Explained",
                                "पब्लिक IP बनाम प्राइवेट IP"
                            ),
                            style = MaterialTheme.typography.titleMedium,
                            color = ElectricBlue
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = tr(
                                language,
                                "• Private IP (192.168.x.x, 10.x.x.x, 172.16-31.x.x): Ghar ke Wi-Fi router ke andar aapke device ko milta hai. Internet par seedhe visible nahi hota.\n• Public IP: Aapke ISP (Jio/Airtel/Broadband) dwara poore router ya mobile connection ko diya gaya address jo websites ko dikhta hai.",
                                "• Private IP (192.168.x.x, 10.x.x.x, 172.16-31.x.x): Assigned locally by your router inside your home/office LAN via NAT.\n• Public IP: Assigned by your ISP to represent your internet gateway to external websites.",
                                "• प्राइवेट IP: आपके राउटर द्वारा लोकल नेटवर्क में दिया जाता है।\n• पब्लिक IP: आपके इंटरनेट प्रदाता (ISP) द्वारा दिया जाता है जो बाहरी वेबसाइट्स को दिखता है।"
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                item {
                    CyberCard {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.GpsFixed,
                                contentDescription = null,
                                tint = NeonGreen
                            )
                            Text(
                                text = tr(
                                    language,
                                    "IP Location vs GPS Location",
                                    "IP Geolocation vs GPS Location",
                                    "IP लोकेशन बनाम GPS लोकेशन"
                                ),
                                style = MaterialTheme.typography.titleMedium,
                                color = NeonGreen
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = tr(
                                language,
                                "• IP Geolocation: Sirf approximate city/region batata hai (aksar 10-100 km door ya telecom gateway ka shahar, aur VPN se badal sakta hai). Iske liye koi Android permission nahi chahiye.\n• GPS / Device Location: Satellites, Wi-Fi aur cell towers se exact ya coarse coordinates nikalta hai (meters se kuch hundred meters tak accurate) — iske liye Android runtime permission aur user consent zaroori hai!",
                                "• IP Geolocation: Estimates city/region from ISP routing tables (often inaccurate by tens of kilometers or points to a telecom hub; masked by VPNs).\n• GPS / Device Location: Uses satellites and nearby signals for precise/coarse coordinates — strictly protected by Android runtime permissions!",
                                "• IP लोकेशन: केवल ISP के आधार पर अनुमानित शहर बताता है।\n• GPS लोकेशन: उपग्रह और सिग्नल से सटीक स्थान बताता है, जिसके लिए Android की अनुमति जरूरी है।"
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        GlowActionButton(
                            text = tr(
                                language,
                                "Open Location Privacy Demo",
                                "Try Location Privacy Demo",
                                "लोकेशन प्राइवेसी डेमो खोलें"
                            ),
                            icon = Icons.Filled.MyLocation,
                            onClick = onOpenLocationDemo,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("ip_info_open_location_demo_button")
                        )
                    }
                }
            }
        }
    }
}
