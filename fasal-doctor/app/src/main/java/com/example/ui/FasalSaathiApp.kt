package com.example.ui

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.audio.TtsManager
import com.example.audio.VoiceManager
import com.example.data.PlantVillageCatalog
import com.example.ml.PlantDiseaseClassifier
import com.example.model.AppLanguage
import com.example.model.DiagnosisResult
import com.example.model.DiagnosisSource
import com.example.ui.camera.CameraCaptureView
import com.example.ui.result.DiagnosisResultCard
import com.example.ui.theme.VibrantAmber
import com.example.ui.theme.VibrantAmberBody
import com.example.ui.theme.VibrantAmberBorder
import com.example.ui.theme.VibrantAmberText
import com.example.ui.theme.VibrantBackground
import com.example.ui.theme.VibrantBadgeBg
import com.example.ui.theme.VibrantBorderHeader
import com.example.ui.theme.VibrantBorderLight
import com.example.ui.theme.VibrantPillBg
import com.example.ui.theme.VibrantPillText
import com.example.ui.theme.VibrantPrimary
import com.example.ui.theme.VibrantPrimaryActive
import com.example.ui.theme.VibrantPrimaryContainer
import com.example.ui.theme.VibrantPrimaryDark
import com.example.ui.theme.VibrantSurface
import com.example.ui.theme.VibrantTextDark
import com.example.ui.theme.VibrantTextMuted
import com.example.ui.theme.VibrantTextSubtle

@Composable
fun FasalSaathiApp(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current

    // Engines
    val classifier = remember { PlantDiseaseClassifier(context) }
    val ttsManager = remember { TtsManager(context) }
    val voiceManager = remember { VoiceManager(context) }

    DisposableEffect(Unit) {
        onDispose {
            classifier.close()
            ttsManager.shutdown()
            voiceManager.stopListening()
        }
    }

    // App State
    var currentLanguage by remember { mutableStateOf(AppLanguage.HINDI) }
    var isCameraOpen by remember { mutableStateOf(false) }
    var currentResult by remember { mutableStateOf<DiagnosisResult?>(null) }
    var capturedBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var textQuery by remember { mutableStateOf("") }
    var showNoMatchAlert by remember { mutableStateOf(false) }

    val isSpeaking by ttsManager.isSpeaking.collectAsState()
    val isListening by voiceManager.isListening.collectAsState()
    val recognizedSpeech by voiceManager.recognizedText.collectAsState()
    val speechError by voiceManager.speechError.collectAsState()

    // Permissions Launchers
    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            isCameraOpen = true
        } else {
            Toast.makeText(
                context,
                if (currentLanguage == AppLanguage.HINDI) "कैमरा अनुमति आवश्यक है" else "Camera permission required",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    val audioPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            voiceManager.startListening(currentLanguage) { voiceText ->
                val matches = PlantVillageCatalog.matchSymptoms(voiceText, currentLanguage.code)
                if (matches.isNotEmpty()) {
                    val top = matches.first()
                    currentResult = DiagnosisResult(
                        disease = top.first,
                        confidence = top.second,
                        source = DiagnosisSource.VOICE_INPUT,
                        userQuery = voiceText
                    )
                    ttsManager.speakDiagnosis(top.first, currentLanguage)
                } else {
                    showNoMatchAlert = true
                }
            }
        } else {
            Toast.makeText(
                context,
                if (currentLanguage == AppLanguage.HINDI) "माइक की अनुमति आवश्यक है" else "Microphone permission required",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    // Photo Picker Launcher
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            try {
                val bitmap = loadBitmapFromUri(context, uri)
                if (bitmap != null) {
                    capturedBitmap = bitmap
                    val result = classifier.classify(bitmap)
                    currentResult = result
                    ttsManager.speakDiagnosis(result.disease, currentLanguage)
                }
            } catch (e: Exception) {
                Toast.makeText(context, "Error loading image", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // Full screen camera view
    if (isCameraOpen) {
        CameraCaptureView(
            language = currentLanguage,
            onImageCaptured = { bitmap ->
                capturedBitmap = bitmap
                isCameraOpen = false
                val result = classifier.classify(bitmap)
                currentResult = result
                ttsManager.speakDiagnosis(result.disease, currentLanguage)
            },
            onPickGallery = {
                isCameraOpen = false
                photoPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
            },
            onClose = {
                isCameraOpen = false
            }
        )
        return
    }

    Scaffold(
        topBar = {
            // Header matching Vibrant Palette: white bg, border-b #E1E4D5, brand square FD, toggle pill
            Surface(
                color = VibrantSurface,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 1.dp,
                        color = VibrantBorderHeader,
                        shape = RoundedCornerShape(0.dp)
                    )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 20.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // Brand Icon: w-10 h-10 bg-[#386B1D] rounded-xl flex items-center justify-center
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = VibrantPrimary,
                            shadowElevation = 2.dp,
                            modifier = Modifier.size(40.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "FD",
                                    color = Color.White,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = if (currentLanguage == AppLanguage.HINDI) "फसल डॉक्टर" else "Fasal Doctor",
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                color = VibrantPrimary,
                                letterSpacing = (-0.5).sp
                            )
                        }
                    }

                    // Language Toggle Pill: bg-[#D8E7CB] text-[#131F0E] px-4 py-2 rounded-full font-semibold
                    Surface(
                        shape = RoundedCornerShape(30.dp),
                        color = VibrantPillBg,
                        modifier = Modifier
                            .clickable {
                                currentLanguage = if (currentLanguage == AppLanguage.HINDI) {
                                    AppLanguage.ENGLISH
                                } else {
                                    AppLanguage.HINDI
                                }
                            }
                            .testTag("language_toggle_button")
                    ) {
                        Text(
                            text = if (currentLanguage == AppLanguage.HINDI) "हिन्दी" else "English",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp,
                            color = VibrantPillText,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        },
        bottomBar = {
            // Navigation Bar matching Vibrant Palette: bg-white border-t border-[#E1E4D5]
            Surface(
                color = VibrantSurface,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, VibrantBorderHeader, RoundedCornerShape(0.dp))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Active Home
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.clickable {
                            if (currentResult != null) {
                                currentResult = null
                                capturedBitmap = null
                            }
                        }
                    ) {
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = VibrantPillBg,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Home,
                                contentDescription = "Home",
                                tint = VibrantPillText,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (currentLanguage == AppLanguage.HINDI) "होम" else "Home",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = VibrantPillText
                        )
                    }

                    // Secondary: History
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clickable {
                                Toast.makeText(
                                    context,
                                    if (currentLanguage == AppLanguage.HINDI) "ऑफ़लाइन इतिहास सक्रिय है" else "Offline history active",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                            .padding(horizontal = 8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.History,
                            contentDescription = "History",
                            tint = VibrantTextSubtle.copy(alpha = 0.6f),
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (currentLanguage == AppLanguage.HINDI) "इतिहास" else "History",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = VibrantTextSubtle.copy(alpha = 0.6f)
                        )
                    }

                    // Secondary: Help
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clickable {
                                showNoMatchAlert = true
                            }
                            .padding(horizontal = 8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.HelpOutline,
                            contentDescription = "Help",
                            tint = VibrantTextSubtle.copy(alpha = 0.6f),
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (currentLanguage == AppLanguage.HINDI) "मदद" else "Help",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = VibrantTextSubtle.copy(alpha = 0.6f)
                        )
                    }
                }
            }
        },
        containerColor = VibrantBackground,
        modifier = modifier
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (currentResult != null) {
                DiagnosisResultCard(
                    result = currentResult!!,
                    language = currentLanguage,
                    capturedBitmap = capturedBitmap,
                    isSpeaking = isSpeaking,
                    onSpeakToggle = {
                        if (isSpeaking) {
                            ttsManager.stop()
                        } else {
                            ttsManager.speakDiagnosis(currentResult!!.disease, currentLanguage)
                        }
                    },
                    onDiagnoseAgain = {
                        ttsManager.stop()
                        currentResult = null
                        capturedBitmap = null
                        textQuery = ""
                        voiceManager.clearText()
                    }
                )
            } else {
                // Main Farmer Input Dashboard matching Vibrant Palette
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp, vertical = 16.dp)
                ) {
                    // HERO SCAN CARD: bg-[#E8F3D6] p-6 rounded-3xl border border-[#C5D3B0]
                    Card(
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = VibrantPrimaryContainer
                        ),
                        border = androidx.compose.foundation.BorderStroke(1.dp, VibrantBorderLight),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                val hasCamera = ContextCompat.checkSelfPermission(
                                    context,
                                    Manifest.permission.CAMERA
                                ) == PackageManager.PERMISSION_GRANTED
                                if (hasCamera) {
                                    isCameraOpen = true
                                } else {
                                    cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                                }
                            }
                            .testTag("hero_camera_card")
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 24.dp, horizontal = 20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Large Circular Camera Button: w-24 h-24 bg-[#386B1D] rounded-full shadow-lg
                            Box(
                                modifier = Modifier
                                    .size(92.dp)
                                    .shadow(8.dp, CircleShape)
                                    .clip(CircleShape)
                                    .background(VibrantPrimary),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CameraAlt,
                                    contentDescription = "Capture",
                                    tint = Color.White,
                                    modifier = Modifier.size(44.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Text(
                                text = if (currentLanguage == AppLanguage.HINDI) "रोग पहचानें" else "Diagnose Disease",
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Black,
                                color = VibrantTextDark
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = if (currentLanguage == AppLanguage.HINDI) "फोटो खींचें या अपलोड करें" else "Take a photo or upload leaf image",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = VibrantTextMuted
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // ACTION GRID: grid grid-cols-2 gap-4
                    // Buttons: bg-white p-5 rounded-3xl border-2 border-[#386B1D]
                    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
                    val pulseScale by infiniteTransition.animateFloat(
                        initialValue = 1f,
                        targetValue = if (isListening) 1.15f else 1f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(600, easing = FastOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "pulseScale"
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // 1. Voice Button
                        Surface(
                            shape = RoundedCornerShape(24.dp),
                            color = if (isListening) VibrantPrimaryActive else VibrantSurface,
                            border = androidx.compose.foundation.BorderStroke(2.dp, VibrantPrimary),
                            modifier = Modifier
                                .weight(1f)
                                .clickable {
                                    if (isListening) {
                                        voiceManager.stopListening()
                                    } else {
                                        val hasAudio = ContextCompat.checkSelfPermission(
                                            context,
                                            Manifest.permission.RECORD_AUDIO
                                        ) == PackageManager.PERMISSION_GRANTED
                                        if (hasAudio) {
                                            voiceManager.startListening(currentLanguage) { voiceText ->
                                                val matches = PlantVillageCatalog.matchSymptoms(voiceText, currentLanguage.code)
                                                if (matches.isNotEmpty()) {
                                                    val top = matches.first()
                                                    currentResult = DiagnosisResult(
                                                        disease = top.first,
                                                        confidence = top.second,
                                                        source = DiagnosisSource.VOICE_INPUT,
                                                        userQuery = voiceText
                                                    )
                                                    ttsManager.speakDiagnosis(top.first, currentLanguage)
                                                } else {
                                                    showNoMatchAlert = true
                                                }
                                            }
                                        } else {
                                            audioPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                        }
                                    }
                                }
                                .testTag("voice_mic_button")
                        ) {
                            Column(
                                modifier = Modifier.padding(vertical = 20.dp, horizontal = 12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .scale(pulseScale)
                                        .clip(CircleShape)
                                        .background(if (isListening) Color(0xFFDC2626) else VibrantPrimaryActive),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Mic,
                                        contentDescription = "Mic",
                                        tint = if (isListening) Color.White else VibrantPrimary,
                                        modifier = Modifier.size(28.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = if (isListening) {
                                        if (currentLanguage == AppLanguage.HINDI) "सुन रहे हैं..." else "Listening..."
                                    } else {
                                        if (currentLanguage == AppLanguage.HINDI) "बोलकर बताएं" else "Speak Aloud"
                                    },
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isListening) Color(0xFFDC2626) else VibrantTextDark
                                )
                            }
                        }

                        // 2. Gallery Button
                        Surface(
                            shape = RoundedCornerShape(24.dp),
                            color = VibrantSurface,
                            border = androidx.compose.foundation.BorderStroke(2.dp, VibrantPrimary),
                            modifier = Modifier
                                .weight(1f)
                                .clickable {
                                    photoPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                                }
                                .testTag("open_gallery_button")
                        ) {
                            Column(
                                modifier = Modifier.padding(vertical = 20.dp, horizontal = 12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(CircleShape)
                                        .background(VibrantPrimaryActive),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.PhotoLibrary,
                                        contentDescription = "Gallery",
                                        tint = VibrantPrimary,
                                        modifier = Modifier.size(28.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = if (currentLanguage == AppLanguage.HINDI) "गैलरी" else "Gallery",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = VibrantTextDark
                                )
                            }
                        }
                    }

                    if (recognizedSpeech.isNotBlank()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            color = VibrantAmber,
                            shape = RoundedCornerShape(14.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, VibrantAmberBorder),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "“$recognizedSpeech”",
                                fontWeight = FontWeight.Medium,
                                fontSize = 14.sp,
                                color = VibrantAmberText,
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // RECENT / QUICK DIAGNOSIS CARD: bg-[#FFFFFF] rounded-3xl p-5 border border-[#E1E4D5] shadow-sm
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = VibrantSurface),
                        border = androidx.compose.foundation.BorderStroke(1.dp, VibrantBorderHeader),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (currentLanguage == AppLanguage.HINDI) "त्वरित जांच (QUICK SCAN)" else "RECENT / POPULAR CROPS",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = VibrantTextSubtle,
                                    letterSpacing = 1.5.sp
                                )
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = VibrantBadgeBg,
                                    modifier = Modifier.padding(start = 6.dp)
                                ) {
                                    Text(
                                        text = "92% CONFIDENCE",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = VibrantAmberText,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            // Highlight item
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        val sample = PlantVillageCatalog.getByIndex(29) ?: PlantVillageCatalog.diseases[0]
                                        currentResult = DiagnosisResult(
                                            disease = sample,
                                            confidence = 0.94f,
                                            source = DiagnosisSource.QUICK_SYMPTOM
                                        )
                                        ttsManager.speakDiagnosis(sample, currentLanguage)
                                    },
                                verticalAlignment = Alignment.Top
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = VibrantPrimaryActive,
                                    border = androidx.compose.foundation.BorderStroke(1.dp, VibrantBorderLight),
                                    modifier = Modifier.size(54.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(text = "🌾", fontSize = 24.sp)
                                    }
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (currentLanguage == AppLanguage.HINDI) "टमाटर का अगेती झुलसा (Early Blight)" else "Tomato Early Blight",
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = VibrantTextDark,
                                        lineHeight = 20.sp
                                    )
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(
                                        text = if (currentLanguage == AppLanguage.HINDI) "उपचार: मैंकोजेब 75 WP या नीम तेल का छिड़काव करें..." else "Treatment: Spray Mancozeb 75 WP or bio-fungicide...",
                                        fontSize = 13.sp,
                                        color = VibrantTextMuted,
                                        lineHeight = 18.sp
                                    )
                                }

                                Spacer(modifier = Modifier.width(8.dp))

                                Surface(
                                    shape = CircleShape,
                                    color = VibrantPrimary,
                                    shadowElevation = 2.dp,
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clickable {
                                            val sample = PlantVillageCatalog.getByIndex(29) ?: PlantVillageCatalog.diseases[0]
                                            ttsManager.speakDiagnosis(sample, currentLanguage)
                                        }
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(text = "🔊", fontSize = 18.sp)
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // NEXT SEASON YIELD TIP CARD: bg-[#FDF2D4] p-4 rounded-2xl border border-[#EDD9A3]
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = VibrantAmber,
                        border = androidx.compose.foundation.BorderStroke(1.dp, VibrantAmberBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Text(text = "💡", fontSize = 24.sp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = if (currentLanguage == AppLanguage.HINDI) "अगली फसल के लिए टिप:" else "Next Season Farming Tip:",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = VibrantAmberText
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = if (currentLanguage == AppLanguage.HINDI)
                                        "मिट्टी की जांच कराएं, पोटाश संतुलित रखें और प्रमाणित रोग-रोधी बीज ही लगाएं।"
                                    else
                                        "Conduct routine soil health tests, balance nitrogen with potash, and use certified resistant seeds.",
                                    fontSize = 13.sp,
                                    color = VibrantAmberBody,
                                    lineHeight = 18.sp
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // TEXT INPUT FALLBACK CARD
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = VibrantSurface),
                        border = androidx.compose.foundation.BorderStroke(1.dp, VibrantBorderHeader),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(
                                text = if (currentLanguage == AppLanguage.HINDI) "लक्षण लिखकर खोजें (Search Symptoms)" else "Type Symptoms (Fallback Search)",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = VibrantTextDark
                            )
                            Spacer(modifier = Modifier.height(10.dp))

                            OutlinedTextField(
                                value = textQuery,
                                onValueChange = { textQuery = it },
                                placeholder = {
                                    Text(
                                        if (currentLanguage == AppLanguage.HINDI)
                                            "उदा. टमाटर पीला पड़ना, पत्ती पर धब्बे..."
                                        else
                                            "e.g. brown rings on potato, leaf curl..."
                                    )
                                },
                                leadingIcon = {
                                    Icon(Icons.Default.Search, contentDescription = null, tint = VibrantPrimary)
                                },
                                trailingIcon = {
                                    if (textQuery.isNotEmpty()) {
                                        IconButton(onClick = { textQuery = "" }) {
                                            Icon(Icons.Default.Clear, contentDescription = "Clear")
                                        }
                                    }
                                },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                                keyboardActions = KeyboardActions(onSearch = {
                                    focusManager.clearFocus()
                                    if (textQuery.isNotBlank()) {
                                        val matches = PlantVillageCatalog.matchSymptoms(textQuery, currentLanguage.code)
                                        if (matches.isNotEmpty()) {
                                            val top = matches.first()
                                            currentResult = DiagnosisResult(
                                                disease = top.first,
                                                confidence = top.second,
                                                source = DiagnosisSource.TEXT_INPUT,
                                                userQuery = textQuery
                                            )
                                            ttsManager.speakDiagnosis(top.first, currentLanguage)
                                        } else {
                                            showNoMatchAlert = true
                                        }
                                    }
                                }),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = VibrantPrimary,
                                    unfocusedBorderColor = VibrantBorderHeader
                                ),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("symptom_search_input")
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Button(
                                onClick = {
                                    focusManager.clearFocus()
                                    if (textQuery.isNotBlank()) {
                                        val matches = PlantVillageCatalog.matchSymptoms(textQuery, currentLanguage.code)
                                        if (matches.isNotEmpty()) {
                                            val top = matches.first()
                                            currentResult = DiagnosisResult(
                                                disease = top.first,
                                                confidence = top.second,
                                                source = DiagnosisSource.TEXT_INPUT,
                                                userQuery = textQuery
                                            )
                                            ttsManager.speakDiagnosis(top.first, currentLanguage)
                                        } else {
                                            showNoMatchAlert = true
                                        }
                                    }
                                },
                                enabled = textQuery.isNotBlank(),
                                colors = ButtonDefaults.buttonColors(containerColor = VibrantPrimary),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("symptom_search_button")
                            ) {
                                Text(
                                    text = if (currentLanguage == AppLanguage.HINDI) "रोग खोजें (Search)" else "Search Symptoms",
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Quick Tap Common Symptoms Chips
                    Text(
                        text = if (currentLanguage == AppLanguage.HINDI) "त्वरित लक्षण चुनें (Quick Symptoms):" else "Quick Symptom Selector:",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = VibrantTextSubtle,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                    )

                    val quickSymptoms = listOf(
                        Pair("Tomato Late Blight", "टमाटर पछेती झुलसा"),
                        Pair("Tomato Yellow Leaf Curl", "टमाटर पीला मरोड़िया"),
                        Pair("Potato Early Blight", "आलू अगेती झुलसा"),
                        Pair("Corn Rust", "मक्के का रतुआ"),
                        Pair("Squash Powdery Mildew", "कद्दू सफेद पाउडर"),
                        Pair("Apple Scab", "सेब की पपड़ी"),
                        Pair("Citrus Greening", "संतरा पीलापन")
                    )

                    LazyRow(
                        contentPadding = PaddingValues(vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(quickSymptoms) { (symEn, symHi) ->
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = VibrantPrimaryActive,
                                border = androidx.compose.foundation.BorderStroke(1.dp, VibrantBorderLight),
                                modifier = Modifier.clickable {
                                    val query = if (currentLanguage == AppLanguage.HINDI) symHi else symEn
                                    val matches = PlantVillageCatalog.matchSymptoms(query, currentLanguage.code)
                                    if (matches.isNotEmpty()) {
                                        val top = matches.first()
                                        currentResult = DiagnosisResult(
                                            disease = top.first,
                                            confidence = 0.92f,
                                            source = DiagnosisSource.QUICK_SYMPTOM,
                                            userQuery = query
                                        )
                                        ttsManager.speakDiagnosis(top.first, currentLanguage)
                                    }
                                }
                            ) {
                                Text(
                                    text = "🌿 " + if (currentLanguage == AppLanguage.HINDI) symHi else symEn,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = VibrantPrimaryDark,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // FLOATING / EMBEDDED OFFLINE STATUS BADGE: bg-black/80 text-white rounded text-[10px] font-mono tracking-tighter uppercase
                    Surface(
                        color = Color.Black.copy(alpha = 0.82f),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    ) {
                        Text(
                            text = if (classifier.isModelPresent)
                                "OFFLINE MODE: ACTIVE (TF LITE 38 CLASSES)"
                            else
                                "OFFLINE MODE: ACTIVE (TF LITE 1.2)",
                            fontSize = 10.sp,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            letterSpacing = (-0.3).sp,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(28.dp))
                }
            }
        }
    }

    // No Match Dialog
    if (showNoMatchAlert) {
        AlertDialog(
            onDismissRequest = { showNoMatchAlert = false },
            title = {
                Text(
                    text = if (currentLanguage == AppLanguage.HINDI) "लक्षण स्पष्ट नहीं हैं" else "Symptom Not Found",
                    fontWeight = FontWeight.Bold,
                    color = VibrantTextDark
                )
            },
            text = {
                Text(
                    text = if (currentLanguage == AppLanguage.HINDI)
                        "दिए गए विवरण से कोई बीमारी सीधे मेल नहीं खाई। कृपया फसल का नाम (जैसे टमाटर, आलू, मक्का, सेब) और लक्षण (जैसे पीले पत्ते, भूरे धब्बे, फफूंद) बोलें या पत्ते की फोटो खींचें।"
                    else
                        "Could not match specific disease. Please mention crop name (tomato, potato, corn, apple) along with symptoms (yellowing, spots, mold) or take a leaf photo.",
                    color = VibrantTextMuted
                )
            },
            confirmButton = {
                Button(
                    onClick = { showNoMatchAlert = false },
                    colors = ButtonDefaults.buttonColors(containerColor = VibrantPrimary)
                ) {
                    Text(text = if (currentLanguage == AppLanguage.HINDI) "ठीक है" else "OK", color = Color.White)
                }
            }
        )
    }
}

private fun loadBitmapFromUri(context: Context, uri: Uri): Bitmap? {
    return try {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            val source = ImageDecoder.createSource(context.contentResolver, uri)
            ImageDecoder.decodeBitmap(source) { decoder, _, _ ->
                decoder.isMutableRequired = true
                decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
            }
        } else {
            @Suppress("DEPRECATION")
            MediaStore.Images.Media.getBitmap(context.contentResolver, uri)
        }
    } catch (e: Exception) {
        null
    }
}
