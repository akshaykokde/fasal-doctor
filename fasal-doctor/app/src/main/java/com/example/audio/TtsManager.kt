package com.example.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import com.example.model.AppLanguage
import com.example.model.CropDiseaseInfo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

class TtsManager(private val context: Context) : TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = null
    private var isInitialized = false

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    init {
        tts = TextToSpeech(context, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            isInitialized = true
            tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {
                    _isSpeaking.value = true
                }

                override fun onDone(utteranceId: String?) {
                    _isSpeaking.value = false
                }

                @Deprecated("Deprecated in Java")
                override fun onError(utteranceId: String?) {
                    _isSpeaking.value = false
                }
            })
            Log.d(TAG, "TextToSpeech initialized successfully")
        } else {
            Log.e(TAG, "TextToSpeech initialization failed with status $status")
        }
    }

    fun speakDiagnosis(disease: CropDiseaseInfo, language: AppLanguage) {
        if (!isInitialized || tts == null) {
            Log.w(TAG, "TTS not yet initialized")
            return
        }

        stop()

        val locale = if (language == AppLanguage.HINDI) {
            Locale("hi", "IN")
        } else {
            Locale.ENGLISH
        }

        val result = tts?.setLanguage(locale)
        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            Log.w(TAG, "TTS Language $locale not supported, falling back to default")
            tts?.setLanguage(Locale.getDefault())
        }

        val speechText = if (language == AppLanguage.HINDI) {
            buildString {
                append("जांच का परिणाम: ")
                append(disease.diseaseNameHi)
                append(". ")
                append(disease.explanationHi)
                append("। जैविक उपचार: ")
                append(disease.organicTreatmentsHi.joinToString(". "))
                append("। रासायनिक उपचार: ")
                append(disease.chemicalTreatmentsHi.joinToString(". "))
                append("। अगली फसल के लिए सुझाव: ")
                append(disease.yieldTipHi)
            }
        } else {
            buildString {
                append("Diagnosis result: ")
                append(disease.diseaseNameEn)
                append(" in ")
                append(disease.cropNameEn)
                append(". ")
                append(disease.explanationEn)
                append(". Organic treatment: ")
                append(disease.organicTreatmentsEn.joinToString(". "))
                append(". Chemical treatment: ")
                append(disease.chemicalTreatmentsEn.joinToString(". "))
                append(". Next season tip: ")
                append(disease.yieldTipEn)
            }
        }

        tts?.speak(speechText, TextToSpeech.QUEUE_FLUSH, null, "DIAGNOSIS_UTTERANCE")
        _isSpeaking.value = true
    }

    fun stop() {
        tts?.stop()
        _isSpeaking.value = false
    }

    fun shutdown() {
        stop()
        tts?.shutdown()
        tts = null
    }

    companion object {
        private const val TAG = "TtsManager"
    }
}
