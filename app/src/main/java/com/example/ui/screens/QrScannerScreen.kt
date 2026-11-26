package com.example.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.OptIn
import androidx.camera.core.CameraSelector
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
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
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.core.AppLanguage
import com.example.core.UrlAnalysisResult
import com.example.core.UrlRiskLevel
import com.example.core.tr
import com.example.ui.components.CyberCard
import com.example.ui.components.CyberTopBar
import com.example.ui.components.GlowActionButton
import com.example.ui.components.UrlRiskResultCard
import com.example.ui.theme.CyberAmber
import com.example.ui.theme.CyberCrimson
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.NeonGreen
import com.google.mlkit.vision.barcode.BarcodeScannerOptions
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.common.InputImage
import java.util.concurrent.Executors

@Composable
fun QrScannerScreen(
    language: AppLanguage,
    onAnalyzePayload: (String) -> UrlAnalysisResult,
    onRecordQrScan: (String, String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current

    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED
        )
    }
    var cameraActive by remember { mutableStateOf(false) }
    var permissionDeniedOnce by remember { mutableStateOf(false) }
    var cameraError by remember { mutableStateOf<String?>(null) }

    var scannedRawPayload by remember { mutableStateOf<String?>(null) }
    var urlCheckResult by remember { mutableStateOf<UrlAnalysisResult?>(null) }
    var manualQrInput by remember { mutableStateOf("") }
    var showOpenWarningDialog by remember { mutableStateOf(false) }
    var copiedMessage by remember { mutableStateOf(false) }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasCameraPermission = granted
        if (granted) {
            cameraActive = true
            permissionDeniedOnce = false
            cameraError = null
        } else {
            permissionDeniedOnce = true
            cameraActive = false
        }
    }

    fun handleDecodedPayload(payload: String) {
        val clean = payload.trim()
        if (clean.isEmpty()) return
        scannedRawPayload = clean
        cameraActive = false
        copiedMessage = false
        val isHttpLike = clean.startsWith("http://", ignoreCase = true) ||
            clean.startsWith("https://", ignoreCase = true) ||
            (clean.contains(".") && !clean.contains(" ") && !clean.startsWith("upi://", ignoreCase = true))
        if (isHttpLike) {
            val result = onAnalyzePayload(clean)
            urlCheckResult = result
            onRecordQrScan(result.normalizedUrl, result.riskLevel.name)
        } else {
            urlCheckResult = null
            onRecordQrScan(clean, if (clean.startsWith("upi://", ignoreCase = true)) "UPI_PAYMENT_QR" else "TEXT_PAYLOAD")
        }
    }

    if (showOpenWarningDialog && scannedRawPayload != null) {
        val targetUrl = urlCheckResult?.normalizedUrl ?: scannedRawPayload!!
        AlertDialog(
            onDismissRequest = { showOpenWarningDialog = false },
            title = {
                Text(tr(language, "External Link Warning", "Confirm External Destination", "बाहरी लिंक चेतावनी"))
            },
            text = {
                Text(
                    tr(
                        language,
                        "Kya aap sure hain ki aap yeh link browser mein kholna chahte hain?\n\n$targetUrl",
                        "Review the full destination before opening it in your browser:\n\n$targetUrl",
                        "क्या आप वाकई यह लिंक ब्राउज़र में खोलना चाहते हैं?\n\n$targetUrl"
                    )
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showOpenWarningDialog = false
                        runCatching {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(targetUrl))
                            context.startActivity(intent)
                        }
                    }
                ) {
                    Text(tr(language, "Open Anyway", "Open in Browser", "ब्राउज़र में खोलें"))
                }
            },
            dismissButton = {
                TextButton(onClick = { showOpenWarningDialog = false }) {
                    Text(tr(language, "Cancel", "Cancel", "रद्द करें"))
                }
            }
        )
    }

    Column(modifier = modifier.fillMaxSize()) {
        CyberTopBar(
            title = tr(language, "Safe QR Scanner", "Safe QR Scanner", "सुरक्षित QR स्कैनर"),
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
                    CyberCard(borderColor = ElectricBlue.copy(alpha = 0.55f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.QrCodeScanner,
                                contentDescription = null,
                                tint = ElectricBlue,
                                modifier = Modifier.size(26.dp)
                            )
                            Text(
                                text = tr(
                                    language,
                                    "Preview URL Before Opening",
                                    "Inspect QR Destination Before Opening",
                                    "खोलने से पहले QR का URL देखें"
                                ),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = tr(
                                language,
                                "Cyber Suraksha kabhi QR link ko bina dikhaye open nahi karta. Camera permission sirf scan ke samay li jaati hai.",
                                "Cyber Suraksha never auto-opens scanned QR links. Camera permission is requested only when you activate the scanner.",
                                "Cyber Suraksha कभी भी बिना दिखाए QR लिंक नहीं खोलता। कैमरा अनुमति केवल स्कैन शुरू करने पर मांगी जाती है।"
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        if (cameraActive && hasCameraPermission) {
                            QrCameraPreviewBox(
                                onQrDetected = { raw -> handleDecodedPayload(raw) },
                                onCameraError = { err ->
                                    cameraError = err
                                    cameraActive = false
                                }
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            OutlinedButton(
                                onClick = { cameraActive = false },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(tr(language, "Stop Camera", "Stop Camera", "कैमरा बंद करें"))
                            }
                        } else {
                            GlowActionButton(
                                text = if (hasCameraPermission) {
                                    tr(language, "Start Camera QR Scan", "Start Camera QR Scan", "कैमरा QR स्कैन शुरू करें")
                                } else {
                                    tr(language, "Grant Camera & Scan QR", "Enable Camera & Scan QR", "कैमरा अनुमति दें व स्कैन करें")
                                },
                                icon = Icons.Filled.CameraAlt,
                                onClick = {
                                    if (hasCameraPermission) {
                                        cameraActive = true
                                        cameraError = null
                                    } else {
                                        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("qr_start_camera_button")
                            )
                        }

                        if (permissionDeniedOnce && !hasCameraPermission) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Surface(
                                color = CyberAmber.copy(alpha = 0.12f),
                                border = BorderStroke(1.dp, CyberAmber.copy(alpha = 0.5f)),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = tr(
                                            language,
                                            "Camera permission deny ki gayi hai. QR scan karne ke liye App Settings mein Camera allow karein, ya niche QR text test karein.",
                                            "Camera permission was denied. Enable Camera in App Settings to scan physical QR codes, or paste a QR payload below.",
                                            "कैमरा अनुमति अस्वीकार की गई है। सेटिंग्स से अनुमति दें या नीचे QR टेक्स्ट जांचें।"
                                        ),
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    TextButton(
                                        onClick = {
                                            val intent = Intent(
                                                Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                                                Uri.fromParts("package", context.packageName, null)
                                            )
                                            context.startActivity(intent)
                                        }
                                    ) {
                                        Text(tr(language, "Open App Settings", "Open App Settings", "ऐप सेटिंग्स खोलें"))
                                    }
                                }
                            }
                        }

                        if (cameraError != null) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = cameraError!!,
                                style = MaterialTheme.typography.bodySmall,
                                color = CyberCrimson
                            )
                        }
                    }
                }

                // Decoded QR Result Inspection
                if (scannedRawPayload != null) {
                    val payload = scannedRawPayload!!
                    item {
                        CyberCard(
                            borderColor = NeonGreen.copy(alpha = 0.65f),
                            containerColor = MaterialTheme.colorScheme.surface
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = tr(language, "EXTRACTED QR PAYLOAD", "EXTRACTED QR PAYLOAD", "स्कैन किया गया QR डेटा"),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = NeonGreen
                                )
                                TextButton(
                                    onClick = {
                                        scannedRawPayload = null
                                        urlCheckResult = null
                                        if (hasCameraPermission) cameraActive = true
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Refresh,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.size(4.dp))
                                    Text(tr(language, "Scan Again", "Scan Again", "फिर स्कैन करें"))
                                }
                            }
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = payload,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontFamily = JetBrainsMonoFamily),
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }

                            if (payload.startsWith("upi://", ignoreCase = true)) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Surface(
                                    color = CyberAmber.copy(alpha = 0.14f),
                                    border = BorderStroke(1.dp, CyberAmber.copy(alpha = 0.6f)),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.WarningAmber,
                                            contentDescription = null,
                                            tint = CyberAmber
                                        )
                                        Text(
                                            text = tr(
                                                language,
                                                "UPI Payment QR Detected! Yaad rakhein: Paise RECEIVE karne ke liye kabhi QR scan ya UPI PIN nahi dalna hota.",
                                                "UPI Payment QR Detected! Remember: never scan a payment QR or enter your UPI PIN to receive money.",
                                                "UPI पेमेंट QR मिला! याद रखें: पैसे प्राप्त करने के लिए कभी पिन दर्ज न करें।"
                                            ),
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                OutlinedButton(
                                    onClick = {
                                        clipboard.setText(AnnotatedString(payload))
                                        copiedMessage = true
                                    },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.ContentCopy,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.size(6.dp))
                                    Text(if (copiedMessage) "Copied" else tr(language, "Copy", "Copy", "कॉपी"))
                                }
                                if (urlCheckResult != null && urlCheckResult?.riskLevel != UrlRiskLevel.INVALID) {
                                    GlowActionButton(
                                        text = tr(language, "Open URL", "Open URL", "URL खोलें"),
                                        icon = Icons.AutoMirrored.Filled.OpenInNew,
                                        onClick = { showOpenWarningDialog = true },
                                        accentColor = if (urlCheckResult?.riskLevel == UrlRiskLevel.HIGH_SUSPICIOUS_INDICATORS) {
                                            CyberCrimson
                                        } else {
                                            ElectricBlue
                                        },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }

                    if (urlCheckResult != null) {
                        item {
                            UrlRiskResultCard(result = urlCheckResult!!)
                        }
                    }
                }

                // Manual QR Payload Test (useful on emulators or for testing copied QR text)
                item {
                    CyberCard {
                        Text(
                            text = tr(
                                language,
                                "Test Decoded QR Text / URL",
                                "Inspect Copied QR Payload",
                                "QR टेक्स्ट या URL मैन्युअल जांचें"
                            ),
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = manualQrInput,
                            onValueChange = { manualQrInput = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("qr_manual_payload_input"),
                            label = { Text("http://qr-prize-claim.xyz/login") },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    val sample = "http://bank-kyc-alert.verify-now.xyz/login"
                                    manualQrInput = sample
                                    handleDecodedPayload(sample)
                                },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(tr(language, "Sample Quishing", "Sample QR Test", "उदाहरण जांचें"))
                            }
                            GlowActionButton(
                                text = tr(language, "Inspect", "Inspect", "जांचें"),
                                onClick = { handleDecodedPayload(manualQrInput) },
                                enabled = manualQrInput.isNotBlank(),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("qr_manual_inspect_button")
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalGetImage::class)
@Composable
private fun QrCameraPreviewBox(
    onQrDetected: (String) -> Unit,
    onCameraError: (String) -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val cameraExecutor = remember { Executors.newSingleThreadExecutor() }
    val barcodeScanner = remember {
        val options = BarcodeScannerOptions.Builder()
            .setBarcodeFormats(Barcode.FORMAT_QR_CODE)
            .build()
        BarcodeScanning.getClient(options)
    }

    DisposableEffect(Unit) {
        onDispose {
            runCatching { barcodeScanner.close() }
            runCatching { cameraExecutor.shutdown() }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp)
            .clip(RoundedCornerShape(16.dp))
    ) {
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { ctx ->
                val previewView = PreviewView(ctx)
                val cameraProviderFuture = ProcessCameraProvider.getInstance(ctx)
                cameraProviderFuture.addListener(
                    {
                        try {
                            val cameraProvider = cameraProviderFuture.get()
                            val preview = Preview.Builder().build().also {
                                it.surfaceProvider = previewView.surfaceProvider
                            }
                            val imageAnalysis = ImageAnalysis.Builder()
                                .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                                .build()

                            var handled = false
                            imageAnalysis.setAnalyzer(cameraExecutor) { imageProxy ->
                                val mediaImage = imageProxy.image
                                if (mediaImage != null && !handled) {
                                    val inputImage = InputImage.fromMediaImage(
                                        mediaImage,
                                        imageProxy.imageInfo.rotationDegrees
                                    )
                                    barcodeScanner.process(inputImage)
                                        .addOnSuccessListener { barcodes ->
                                            val value = barcodes.firstOrNull()?.rawValue
                                            if (!value.isNullOrBlank() && !handled) {
                                                handled = true
                                                previewView.post { onQrDetected(value) }
                                            }
                                        }
                                        .addOnCompleteListener {
                                            imageProxy.close()
                                        }
                                } else {
                                    imageProxy.close()
                                }
                            }

                            cameraProvider.unbindAll()
                            cameraProvider.bindToLifecycle(
                                lifecycleOwner,
                                CameraSelector.DEFAULT_BACK_CAMERA,
                                preview,
                                imageAnalysis
                            )
                        } catch (e: Exception) {
                            previewView.post {
                                onCameraError(e.localizedMessage ?: "Camera preview unavailable on this device.")
                            }
                        }
                    },
                    ContextCompat.getMainExecutor(ctx)
                )
                previewView
            }
        )
    }
}
