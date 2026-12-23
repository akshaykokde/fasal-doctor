package com.example.ui.result

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.DiagnosisResult
import com.example.ui.theme.VibrantAmber
import com.example.ui.theme.VibrantAmberBody
import com.example.ui.theme.VibrantAmberBorder
import com.example.ui.theme.VibrantAmberText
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
fun DiagnosisResultCard(
    result: DiagnosisResult,
    language: AppLanguage,
    capturedBitmap: Bitmap?,
    isSpeaking: Boolean,
    onSpeakToggle: () -> Unit,
    onDiagnoseAgain: () -> Unit,
    modifier: Modifier = Modifier
) {
    val disease = result.disease
    val scrollState = rememberScrollState()

    val badgeColor = when {
        disease.isHealthy -> VibrantPrimary
        result.confidence >= 0.75f -> Color(0xFFB91C1C)
        else -> Color(0xFFD97706)
    }

    val statusTitle = if (language == AppLanguage.HINDI) {
        if (disease.isHealthy) "स्वस्थ फसल" else "रोग का पता चला"
    } else {
        if (disease.isHealthy) "Healthy Crop" else "Disease Detected"
    }

    val diseaseName = if (language == AppLanguage.HINDI) disease.diseaseNameHi else disease.diseaseNameEn
    val cropName = if (language == AppLanguage.HINDI) disease.cropNameHi else disease.cropNameEn
    val explanation = if (language == AppLanguage.HINDI) disease.explanationHi else disease.explanationEn
    val organicList = if (language == AppLanguage.HINDI) disease.organicTreatmentsHi else disease.organicTreatmentsEn
    val chemicalList = if (language == AppLanguage.HINDI) disease.chemicalTreatmentsHi else disease.chemicalTreatmentsEn
    val yieldTip = if (language == AppLanguage.HINDI) disease.yieldTipHi else disease.yieldTipEn

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(18.dp)
    ) {
        // Top Header Banner in Vibrant Palette
        Card(
            shape = RoundedCornerShape(26.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (disease.isHealthy) VibrantPrimaryContainer else VibrantSurface
            ),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                if (disease.isHealthy) VibrantBorderLight else VibrantBorderHeader
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = badgeColor,
                        shape = RoundedCornerShape(30.dp),
                        modifier = Modifier.padding(bottom = 4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                        ) {
                            Icon(
                                imageVector = if (disease.isHealthy) Icons.Default.CheckCircle else Icons.Default.Warning,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = statusTitle,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }

                    // Confidence Score Pill matching Vibrant Palette badge
                    Surface(
                        color = VibrantBadgeBg,
                        shape = RoundedCornerShape(20.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, VibrantAmberBorder)
                    ) {
                        Text(
                            text = "${(result.confidence * 100).toInt()}% " + (if (language == AppLanguage.HINDI) "CONFIDENCE" else "CONFIDENCE"),
                            color = VibrantAmberText,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Crop and Disease Display
                Text(
                    text = cropName,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = VibrantTextSubtle
                )
                Text(
                    text = diseaseName,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Black,
                    color = VibrantTextDark,
                    lineHeight = 28.sp
                )

                if (capturedBitmap != null) {
                    Spacer(modifier = Modifier.height(14.dp))
                    Image(
                        bitmap = capturedBitmap.asImageBitmap(),
                        contentDescription = "Analyzed leaf",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .border(1.dp, VibrantBorderLight, RoundedCornerShape(18.dp))
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Big Audio "Listen / सुनो" Button with Vibrant Palette Styling
                Button(
                    onClick = onSpeakToggle,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSpeaking) Color(0xFFDC2626) else VibrantPrimary
                    ),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("result_speak_button")
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Default.Stop else Icons.Default.VolumeUp,
                        contentDescription = "Speak Diagnosis",
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isSpeaking) {
                            if (language == AppLanguage.HINDI) "आवाज रोकें (Stop Voice)" else "Stop Speaking"
                        } else {
                            if (language == AppLanguage.HINDI) "🔊 आवाज में सुनें (Listen Aloud)" else "🔊 Listen Aloud"
                        },
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Section 1: Plain Language Explanation
        DiagnosisSectionCard(
            title = if (language == AppLanguage.HINDI) "पौधे में क्या हो रहा है? (कारण व लक्षण)" else "What is happening to the plant?",
            icon = Icons.Default.Info,
            iconTint = VibrantPrimary
        ) {
            Text(
                text = explanation,
                fontSize = 15.sp,
                color = VibrantTextMuted,
                lineHeight = 22.sp
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Section 2: Organic Treatments (जैविक उपचार)
        DiagnosisSectionCard(
            title = if (language == AppLanguage.HINDI) "🌿 जैविक / देसी उपाय (Organic Treatment)" else "🌿 Organic Treatments",
            icon = Icons.Default.Eco,
            iconTint = VibrantPrimary
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                organicList.forEachIndexed { index, step ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = VibrantPrimaryContainer,
                            modifier = Modifier
                                .size(24.dp)
                                .padding(top = 2.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "${index + 1}",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = VibrantPrimaryDark
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = step,
                            fontSize = 14.sp,
                            color = VibrantTextDark,
                            lineHeight = 20.sp,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Section 3: Chemical Treatments (रासायनिक दवा)
        DiagnosisSectionCard(
            title = if (language == AppLanguage.HINDI) "🧪 रासायनिक उपचार (Chemical Spray)" else "🧪 Chemical Treatment Options",
            icon = Icons.Default.Science,
            iconTint = Color(0xFF7C3AED)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                chemicalList.forEachIndexed { index, chemical ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = Color(0xFFF3E8FF),
                            modifier = Modifier
                                .size(24.dp)
                                .padding(top = 2.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "${index + 1}",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = Color(0xFF6B21A8)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = chemical,
                            fontSize = 14.sp,
                            color = VibrantTextDark,
                            lineHeight = 20.sp,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Section 4: Next Season Yield Tip in VibrantAmber style
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = VibrantAmber,
            border = androidx.compose.foundation.BorderStroke(1.dp, VibrantAmberBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(18.dp),
                verticalAlignment = Alignment.Top
            ) {
                Text(text = "💡", fontSize = 24.sp)
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = if (language == AppLanguage.HINDI) "अगली फसल के लिए टिप:" else "Next Season Yield Tip:",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = VibrantAmberText
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = yieldTip,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = VibrantAmberBody,
                        lineHeight = 20.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Diagnose another plant button
        Button(
            onClick = onDiagnoseAgain,
            colors = ButtonDefaults.buttonColors(
                containerColor = VibrantPrimary
            ),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .testTag("diagnose_another_button")
        ) {
            Text(
                text = if (language == AppLanguage.HINDI) "🌱 नई जांच करें (Diagnose Another)" else "🌱 Check Another Crop",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
private fun DiagnosisSectionCard(
    title: String,
    icon: ImageVector,
    iconTint: Color,
    content: @Composable () -> Unit
) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = VibrantSurface
        ),
        border = androidx.compose.foundation.BorderStroke(1.dp, VibrantBorderHeader),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = iconTint.copy(alpha = 0.12f),
                    modifier = Modifier.size(36.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = iconTint,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = VibrantTextDark
                )
            }
            content()
        }
    }
}
