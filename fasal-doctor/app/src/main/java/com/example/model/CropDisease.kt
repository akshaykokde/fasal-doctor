package com.example.model

import android.net.Uri

enum class AppLanguage(val code: String, val displayName: String, val nativeName: String) {
    ENGLISH("en", "English", "English"),
    HINDI("hi", "Hindi", "हिन्दी")
}

enum class DiagnosisSource {
    IMAGE_MODEL,
    VOICE_INPUT,
    TEXT_INPUT,
    QUICK_SYMPTOM
}

data class CropDiseaseInfo(
    val id: String,
    val classIndex: Int,
    val label: String,
    val cropNameEn: String,
    val cropNameHi: String,
    val diseaseNameEn: String,
    val diseaseNameHi: String,
    val isHealthy: Boolean,
    val explanationEn: String,
    val explanationHi: String,
    val organicTreatmentsEn: List<String>,
    val organicTreatmentsHi: List<String>,
    val chemicalTreatmentsEn: List<String>,
    val chemicalTreatmentsHi: List<String>,
    val yieldTipEn: String,
    val yieldTipHi: String,
    val keywordsEn: List<String>,
    val keywordsHi: List<String>
)

data class DiagnosisResult(
    val disease: CropDiseaseInfo,
    val confidence: Float,
    val source: DiagnosisSource,
    val imageUri: Uri? = null,
    val userQuery: String? = null
)
