package com.example

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import androidx.test.core.app.ApplicationProvider
import com.example.ml.PlantDiseaseClassifier
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Fasal Doctor", appName)
  }

  @Test
  fun `classifier initializes and processes different bitmaps`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val classifier = PlantDiseaseClassifier(context)

    // Verify classifier status
    assertNotNull(classifier.modelStatusMessage)

    // Test with image 1: Solid green leaf simulation
    val greenBitmap = Bitmap.createBitmap(300, 300, Bitmap.Config.ARGB_8888).apply {
      eraseColor(Color.rgb(34, 139, 34)) // Forest green
    }
    val result1 = classifier.classify(greenBitmap)
    assertNotNull(result1)
    assertNotNull(result1.disease)
    assertTrue(result1.confidence > 0f)

    // Test with image 2: Spotted brown/yellow leaf simulation
    val spottedBitmap = Bitmap.createBitmap(400, 400, Bitmap.Config.ARGB_8888).apply {
      eraseColor(Color.rgb(139, 69, 19)) // Brown
    }
    val result2 = classifier.classify(spottedBitmap)
    assertNotNull(result2)
    assertNotNull(result2.disease)
    assertTrue(result2.confidence > 0f)

    classifier.close()
  }
}
