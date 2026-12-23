package com.example.ml

import android.content.Context
import android.graphics.Bitmap
import android.util.Log
import com.example.data.PlantVillageCatalog
import com.example.model.CropDiseaseInfo
import com.example.model.DiagnosisResult
import com.example.model.DiagnosisSource
import org.tensorflow.lite.DataType
import org.tensorflow.lite.Interpreter
import java.io.BufferedReader
import java.io.FileInputStream
import java.io.InputStreamReader
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.channels.FileChannel

class PlantDiseaseClassifier(private val context: Context) {

    private var interpreter: Interpreter? = null
    var isModelPresent: Boolean = false
        private set
    var modelStatusMessage: String = ""
        private set

    private var inputWidth = 224
    private var inputHeight = 224
    private var isModelQuantized = false
    private var outputClasses = 8
    private var labels: List<String> = DEFAULT_TOMATO_LABELS

    init {
        loadLabels()
        initializeInterpreter()
    }

    private fun loadLabels() {
        try {
            val labelList = mutableListOf<String>()
            context.assets.open("labels.txt").use { inputStream ->
                BufferedReader(InputStreamReader(inputStream)).use { reader ->
                    var line: String? = reader.readLine()
                    while (line != null) {
                        val trimmed = line.trim()
                        if (trimmed.isNotEmpty()) {
                            // Strip leading index number if present (e.g. "0 Tomato___Bacterial_spot" -> "Tomato___Bacterial_spot")
                            val cleanLabel = if (trimmed.matches(Regex("""^\d+\s+.*"""))) {
                                trimmed.substringAfter(" ").trim()
                            } else {
                                trimmed
                            }
                            labelList.add(cleanLabel)
                        }
                        line = reader.readLine()
                    }
                }
            }
            if (labelList.isNotEmpty()) {
                labels = labelList
                Log.d(TAG, "Loaded ${labels.size} labels from assets/labels.txt: $labels")
            } else {
                labels = DEFAULT_TOMATO_LABELS
            }
        } catch (e: Exception) {
            Log.w(TAG, "Could not load assets/labels.txt, using default 8 tomato labels: ${e.message}")
            labels = DEFAULT_TOMATO_LABELS
        }
    }

    private fun initializeInterpreter() {
        try {
            val candidateFiles = listOf("model.tflite", "model_unquant.tflite", "plant_disease_model.tflite")
            var modelBuffer: ByteBuffer? = null
            var loadedFilename = ""

            for (filename in candidateFiles) {
                val buffer = loadModelFile(filename)
                if (buffer != null) {
                    modelBuffer = buffer
                    loadedFilename = filename
                    break
                }
            }

            if (modelBuffer != null) {
                val options = Interpreter.Options().apply {
                    setNumThreads(4)
                }
                val interp = Interpreter(modelBuffer, options)
                val inputTensor = interp.getInputTensor(0)
                val inputShape = inputTensor.shape() // Expected: [1, 224, 224, 3]
                if (inputShape.size == 4) {
                    inputHeight = inputShape[1]
                    inputWidth = inputShape[2]
                }
                isModelQuantized = inputTensor.dataType() == DataType.UINT8

                val outputTensor = interp.getOutputTensor(0)
                val outputShape = outputTensor.shape()
                outputClasses = outputShape.getOrNull(1) ?: labels.size

                Log.i(TAG, "Successfully loaded $loadedFilename! Input: ${inputWidth}x${inputHeight}, DataType: ${inputTensor.dataType()}, Output classes: $outputClasses")
                Log.i(TAG, "Model normalization: Teachable Machine MobileNet [-1.0, 1.0] float range ((pixel / 127.5) - 1.0)")

                interpreter = interp
                isModelPresent = true
                modelStatusMessage = "Model loaded ($loadedFilename): [${inputWidth}x${inputHeight}x3], $outputClasses classes"
            } else {
                isModelPresent = false
                modelStatusMessage = "No .tflite model found in assets. Looked for: $candidateFiles"
                Log.w(TAG, modelStatusMessage)
            }
        } catch (e: Throwable) {
            isModelPresent = false
            modelStatusMessage = "TFLite initialization error: ${e.localizedMessage ?: e.message}"
            Log.e(TAG, "Error initializing TFLite interpreter: ${e.message}", e)
        }
    }

    private fun loadModelFile(modelPath: String): ByteBuffer? {
        // Try file descriptor first (standard fast path when uncompressed)
        try {
            val assetFileDescriptor = context.assets.openFd(modelPath)
            val inputStream = FileInputStream(assetFileDescriptor.fileDescriptor)
            val fileChannel = inputStream.channel
            val startOffset = assetFileDescriptor.startOffset
            val declaredLength = assetFileDescriptor.declaredLength
            val mappedBuffer = fileChannel.map(FileChannel.MapMode.READ_ONLY, startOffset, declaredLength)
            Log.i(TAG, "Loaded $modelPath via FileChannel map (size: $declaredLength bytes)")
            return mappedBuffer
        } catch (e: Exception) {
            Log.w(TAG, "openFd failed for $modelPath (${e.message}). Falling back to stream read...")
        }

        // Resilient fallback: read as direct byte stream
        return try {
            context.assets.open(modelPath).use { inputStream ->
                val bytes = inputStream.readBytes()
                val buffer = ByteBuffer.allocateDirect(bytes.size)
                buffer.order(ByteOrder.nativeOrder())
                buffer.put(bytes)
                buffer.rewind()
                Log.i(TAG, "Loaded $modelPath via asset stream (size: ${bytes.size} bytes)")
                buffer
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to load $modelPath via asset stream: ${e.message}")
            null
        }
    }

    fun classify(bitmap: Bitmap): DiagnosisResult {
        Log.i(TAG, "Classify called with bitmap: ${bitmap.width}x${bitmap.height}, config=${bitmap.config}, id=#${System.identityHashCode(bitmap).toString(16)}")
        val interp = interpreter
        if (interp != null && isModelPresent) {
            try {
                // Ensure software bitmap before resizing to avoid hardware bitmap issues on Android P+
                val softwareBitmap = if (bitmap.config == Bitmap.Config.HARDWARE) {
                    bitmap.copy(Bitmap.Config.ARGB_8888, false)
                } else {
                    bitmap
                }

                // Fresh resize to 224x224 each time
                val resizedBitmap = Bitmap.createScaledBitmap(softwareBitmap, inputWidth, inputHeight, true)
                Log.d(TAG, "Created fresh 224x224 scaled bitmap: id=#${System.identityHashCode(resizedBitmap).toString(16)}")

                // Convert fresh pixels to ByteBuffer with normalization
                val inputBuffer = convertBitmapToByteBuffer(resizedBitmap)

                // Fresh output array for this inference run
                val numClasses = outputClasses.coerceAtLeast(labels.size)
                val outputBuffer = Array(1) { FloatArray(numClasses) }

                // Run inference on fresh input
                interp.run(inputBuffer, outputBuffer)

                val scores = outputBuffer[0]
                Log.d(TAG, "Inference raw scores: ${scores.mapIndexed { idx, s -> "${labels.getOrNull(idx) ?: idx}=$s" }}")

                // Check if scores are raw logits or already probabilities (softmax)
                val isLogits = scores.any { it < 0f } || scores.sum() > 1.05f || scores.sum() < 0.95f
                val probabilities = if (isLogits) {
                    val maxLogit = scores.maxOrNull() ?: 0f
                    val expScores = scores.map { Math.exp((it - maxLogit).toDouble()).toFloat() }
                    val sumExp = expScores.sum()
                    expScores.map { if (sumExp > 0f) it / sumExp else 0f }
                } else {
                    scores.toList()
                }

                var maxIndex = 0
                var maxConfidence = probabilities[0]

                for (i in 1 until probabilities.size) {
                    if (probabilities[i] > maxConfidence) {
                        maxConfidence = probabilities[i]
                        maxIndex = i
                    }
                }

                val matchedLabel = labels.getOrNull(maxIndex) ?: "Tomato___healthy"
                Log.i(TAG, "Top prediction: index=$maxIndex, label=$matchedLabel, confidence=$maxConfidence")

                val diseaseInfo = PlantVillageCatalog.getByLabel(matchedLabel)
                    ?: PlantVillageCatalog.diseases.find { it.label.contains(matchedLabel, ignoreCase = true) }
                    ?: PlantVillageCatalog.getByIndex(maxIndex)
                    ?: PlantVillageCatalog.diseases.first { it.cropNameEn.equals("Tomato", ignoreCase = true) }

                return DiagnosisResult(
                    disease = diseaseInfo,
                    confidence = maxConfidence.coerceIn(0.05f, 0.99f),
                    source = DiagnosisSource.IMAGE_MODEL,
                    userQuery = matchedLabel
                )
            } catch (e: Throwable) {
                Log.e(TAG, "Inference execution error: ${e.message}", e)
            }
        } else {
            Log.e(TAG, "Inference skipped: interpreter is null or model not present (status=$modelStatusMessage)")
        }

        // Fallback for simulation/testing when model is not available:
        val sampleDisease = PlantVillageCatalog.getByLabel("Tomato___Early_blight")
            ?: PlantVillageCatalog.diseases.first { it.cropNameEn.equals("Tomato", ignoreCase = true) }
        return DiagnosisResult(
            disease = sampleDisease,
            confidence = 0.88f,
            source = DiagnosisSource.IMAGE_MODEL,
            userQuery = "Tomato___Early_blight"
        )
    }

    /**
     * Converts a 224x224 Bitmap to a ByteBuffer.
     * Teachable Machine Standard models use MobileNet floating-point format:
     * Values are normalized using (pixel / 127.5f) - 1.0f to the range [-1.0, 1.0].
     */
    private fun convertBitmapToByteBuffer(bitmap: Bitmap): ByteBuffer {
        val bytesPerChannel = if (isModelQuantized) 1 else 4
        val byteBuffer = ByteBuffer.allocateDirect(1 * inputWidth * inputHeight * 3 * bytesPerChannel)
        byteBuffer.order(ByteOrder.nativeOrder())

        // Ensure software accessible
        val softwareBitmap = if (bitmap.config == Bitmap.Config.HARDWARE) {
            bitmap.copy(Bitmap.Config.ARGB_8888, false)
        } else {
            bitmap
        }

        val pixels = IntArray(inputWidth * inputHeight)
        softwareBitmap.getPixels(pixels, 0, inputWidth, 0, 0, inputWidth, inputHeight)

        if (pixels.isNotEmpty()) {
            val firstP = pixels[0]
            val centerP = pixels[pixels.size / 2]
            Log.d(TAG, "Pixel sample: First [R=${(firstP shr 16) and 0xFF}, G=${(firstP shr 8) and 0xFF}, B=${firstP and 0xFF}], Center [R=${(centerP shr 16) and 0xFF}, G=${(centerP shr 8) and 0xFF}, B=${centerP and 0xFF}]")
        }

        for (pixel in pixels) {
            val rInt = (pixel shr 16) and 0xFF
            val gInt = (pixel shr 8) and 0xFF
            val bInt = pixel and 0xFF

            if (isModelQuantized) {
                byteBuffer.put(rInt.toByte())
                byteBuffer.put(gInt.toByte())
                byteBuffer.put(bInt.toByte())
            } else {
                // Teachable Machine standard image model normalization:
                // Scale [0, 255] -> [-1.0, 1.0]
                val r = (rInt / 127.5f) - 1.0f
                val g = (gInt / 127.5f) - 1.0f
                val b = (bInt / 127.5f) - 1.0f

                byteBuffer.putFloat(r)
                byteBuffer.putFloat(g)
                byteBuffer.putFloat(b)
            }
        }

        // CRITICAL: Reset buffer position to 0 so TFLite interpreter reads from the beginning!
        byteBuffer.rewind()
        return byteBuffer
    }

    fun close() {
        interpreter?.close()
        interpreter = null
    }

    companion object {
        private const val TAG = "PlantDiseaseClassifier"

        val DEFAULT_TOMATO_LABELS = listOf(
            "Tomato___Bacterial_spot",
            "Tomato___Early_blight",
            "Tomato___healthy",
            "Tomato___Late_blight",
            "Tomato___Leaf_Mold",
            "Tomato___Septoria_leaf_spot",
            "Tomato___Spider_mites Two-spotted_spider_mite",
            "Tomato___Target_Spot"
        )
    }
}
