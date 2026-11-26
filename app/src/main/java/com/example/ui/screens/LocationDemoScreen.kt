package com.example.ui.screens

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Looper
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.filled.LocationOff
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.StopCircle
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.core.AppLanguage
import com.example.core.tr
import com.example.ui.components.CyberCard
import com.example.ui.components.CyberTopBar
import com.example.ui.components.GlowActionButton
import com.example.ui.theme.CyberAmber
import com.example.ui.theme.CyberCrimson
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.NeonGreen
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class DemoLocationSnapshot(
    val latitude: Double,
    val longitude: Double,
    val accuracyMeters: Float,
    val provider: String,
    val timestamp: Long
)

@Composable
fun LocationDemoScreen(
    language: AppLanguage,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    var consentChecked by remember { mutableStateOf(false) }
    var isSharingActive by remember { mutableStateOf(false) }
    var isFetchingLocation by remember { mutableStateOf(false) }
    var snapshot by remember { mutableStateOf<DemoLocationSnapshot?>(null) }
    var locationError by remember { mutableStateOf<String?>(null) }
    var permissionDenied by remember { mutableStateOf(false) }

    val fusedClient = remember { LocationServices.getFusedLocationProviderClient(context) }
    val locationManager = remember {
        context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
    }

    val fusedCallback = remember {
        object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                val loc = result.lastLocation ?: return
                isFetchingLocation = false
                locationError = null
                snapshot = DemoLocationSnapshot(
                    latitude = loc.latitude,
                    longitude = loc.longitude,
                    accuracyMeters = loc.accuracy,
                    provider = loc.provider ?: "Fused Coarse",
                    timestamp = loc.time
                )
            }
        }
    }

    val legacyListener = remember {
        LocationListener { loc: Location ->
            isFetchingLocation = false
            locationError = null
            snapshot = DemoLocationSnapshot(
                latitude = loc.latitude,
                longitude = loc.longitude,
                accuracyMeters = loc.accuracy,
                provider = loc.provider ?: "Platform",
                timestamp = loc.time
            )
        }
    }

    fun stopLocationSharing() {
        runCatching { fusedClient.removeLocationUpdates(fusedCallback) }
        runCatching { locationManager.removeUpdates(legacyListener) }
        isSharingActive = false
        isFetchingLocation = false
        snapshot = null
    }

    @SuppressLint("MissingPermission")
    fun startLocationSharing() {
        val granted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        if (!granted) {
            permissionDenied = true
            isSharingActive = false
            return
        }

        permissionDenied = false
        locationError = null
        isSharingActive = true
        isFetchingLocation = true

        fusedClient.lastLocation
            .addOnSuccessListener { loc ->
                if (loc != null && isSharingActive) {
                    isFetchingLocation = false
                    snapshot = DemoLocationSnapshot(
                        latitude = loc.latitude,
                        longitude = loc.longitude,
                        accuracyMeters = loc.accuracy,
                        provider = loc.provider ?: "Fused Coarse",
                        timestamp = loc.time
                    )
                }
            }

        val request = LocationRequest.Builder(Priority.PRIORITY_BALANCED_POWER_ACCURACY, 4_000L)
            .setMinUpdateIntervalMillis(2_000L)
            .build()

        runCatching {
            fusedClient.requestLocationUpdates(request, fusedCallback, Looper.getMainLooper())
        }.onFailure {
            runCatching {
                val provider = when {
                    locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER) -> LocationManager.NETWORK_PROVIDER
                    locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) -> LocationManager.GPS_PROVIDER
                    else -> null
                }
                if (provider != null) {
                    locationManager.requestLocationUpdates(provider, 3_000L, 0f, legacyListener, Looper.getMainLooper())
                } else {
                    isFetchingLocation = false
                    locationError = tr(
                        language,
                        "Device location service band hai. Phone settings mein Location ON karein.",
                        "Device location services appear disabled. Enable Location in device settings to test live updates.",
                        "डिवाइस की लोकेशन सेवा बंद है। परीक्षण के लिए सेटिंग्स में लोकेशन चालू करें।"
                    )
                }
            }
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            startLocationSharing()
        } else {
            permissionDenied = true
            isSharingActive = false
            isFetchingLocation = false
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            stopLocationSharing()
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        CyberTopBar(
            title = tr(language, "Location Privacy Demo", "Location Privacy Demo", "लोकेशन प्राइवेसी डेमो"),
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
                // Consent Notice Card
                item {
                    CyberCard(borderColor = ElectricBlue.copy(alpha = 0.6f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.PrivacyTip,
                                contentDescription = null,
                                tint = ElectricBlue,
                                modifier = Modifier.size(26.dp)
                            )
                            Text(
                                text = tr(
                                    language,
                                    "Clear Consent Notice",
                                    "Educational Location Consent Notice",
                                    "सहमति सूचना (Consent Notice)"
                                ),
                                style = MaterialTheme.typography.titleMedium,
                                color = ElectricBlue
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = tr(
                                language,
                                "Yeh ek educational privacy demo hai. Aapke click karne se pehle koi location permission nahi maangi jayegi. Permission milne par approximate (coarse) coordinates sirf aapki screen par dikhaye jayenge — kisi server par bheje ya save nahi kiye jayenge.",
                                "This is an educational privacy demonstration. Location permission is never requested automatically. Only approximate (coarse) coordinates are shown on your screen while active, and nothing is ever transmitted or stored externally.",
                                "यह एक शैक्षिक प्राइवेसी डेमो है। आपकी सहमति और बटन दबाने के बाद ही अनुमानित लोकेशन दिखाई जाएगी और कोई डेटा बाहर नहीं भेजा जाएगा।"
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Checkbox(
                                checked = consentChecked,
                                onCheckedChange = { consentChecked = it },
                                modifier = Modifier.testTag("location_consent_checkbox")
                            )
                            Text(
                                text = tr(
                                    language,
                                    "Main samajhta hoon aur apni marzi se temporary location demo dekhna chahta hoon.",
                                    "I understand this consent notice and want to preview live location privacy.",
                                    "मैं इस सहमति सूचना को समझता हूँ और लाइव डेमो देखना चाहता हूँ।"
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))

                        if (!isSharingActive) {
                            GlowActionButton(
                                text = tr(
                                    language,
                                    "Request Permission & Start Demo",
                                    "Allow & Start Location Demo",
                                    "अनुमति दें और डेमो शुरू करें"
                                ),
                                icon = Icons.Filled.MyLocation,
                                enabled = consentChecked,
                                onClick = {
                                    val granted = ContextCompat.checkSelfPermission(
                                        context,
                                        Manifest.permission.ACCESS_COARSE_LOCATION
                                    ) == PackageManager.PERMISSION_GRANTED
                                    if (granted) {
                                        startLocationSharing()
                                    } else {
                                        permissionLauncher.launch(Manifest.permission.ACCESS_COARSE_LOCATION)
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("location_start_demo_button")
                            )
                        } else {
                            GlowActionButton(
                                text = tr(language, "Stop Sharing Immediately", "Stop Sharing", "लोकेशन शेयरिंग तुरंत बंद करें"),
                                icon = Icons.Filled.StopCircle,
                                accentColor = CyberCrimson,
                                onClick = { stopLocationSharing() },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("location_stop_sharing_button")
                            )
                        }
                    }
                }

                // Active / Inactive Status Display
                item {
                    if (isSharingActive) {
                        CyberCard(
                            borderColor = NeonGreen.copy(alpha = 0.7f),
                            containerColor = MaterialTheme.colorScheme.surface
                        ) {
                            Text(
                                text = "STATUS: SHARING ACTIVE (ON-DEVICE ONLY)",
                                style = MaterialTheme.typography.labelMedium,
                                color = NeonGreen
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            if (isFetchingLocation && snapshot == null) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    CircularProgressIndicator(modifier = Modifier.size(22.dp))
                                    Text(
                                        text = tr(
                                            language,
                                            "Coarse location update ka intezaar...",
                                            "Waiting for coarse location fix...",
                                            "अनुमानित लोकेशन की प्रतीक्षा हो रही है..."
                                        ),
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            } else if (snapshot != null) {
                                val data = snapshot!!
                                val formattedTime = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                                    .format(Date(data.timestamp))
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = "Latitude  : ${"%.5f".format(data.latitude)}",
                                            style = MaterialTheme.typography.bodyMedium.copy(fontFamily = JetBrainsMonoFamily),
                                            color = NeonGreen
                                        )
                                        Text(
                                            text = "Longitude : ${"%.5f".format(data.longitude)}",
                                            style = MaterialTheme.typography.bodyMedium.copy(fontFamily = JetBrainsMonoFamily),
                                            color = NeonGreen
                                        )
                                        Text(
                                            text = "Accuracy  : ~${data.accuracyMeters.toInt()} meters (${data.provider})",
                                            style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily)
                                        )
                                        Text(
                                            text = "Updated   : $formattedTime",
                                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }

                            if (locationError != null) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = locationError!!,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = CyberAmber
                                )
                            }
                        }
                    } else {
                        CyberCard {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.LocationOff,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Column {
                                    Text(
                                        text = tr(language, "Location Sharing Stopped", "Location Sharing is Off", "लोकेशन शेयरिंग बंद है"),
                                        style = MaterialTheme.typography.titleSmall
                                    )
                                    Text(
                                        text = tr(
                                            language,
                                            "Koi coordinates display ya track nahi ho rahe.",
                                            "No coordinates are being read or displayed.",
                                            "कोई भी लोकेशन निर्देशांक नहीं पढ़ा जा रहा है।"
                                        ),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }

                if (permissionDenied) {
                    item {
                        Surface(
                            color = CyberAmber.copy(alpha = 0.14f),
                            border = BorderStroke(1.dp, CyberAmber.copy(alpha = 0.6f)),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = tr(
                                    language,
                                    "Location permission deny ho gayi hai. Bina permission ke Cyber Suraksha aapki location access nahi kar sakta — aur yahi Android privacy model ki taqat hai!",
                                    "Location permission was denied. Without your permission, no app can access device location — demonstrating Android's permission protection.",
                                    "लोकेशन अनुमति अस्वीकार की गई है। आपकी अनुमति के बिना कोई ऐप लोकेशन नहीं देख सकता।"
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
