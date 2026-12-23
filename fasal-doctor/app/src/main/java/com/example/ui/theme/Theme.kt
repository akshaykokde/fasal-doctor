package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

import androidx.compose.ui.graphics.Color

private val DarkColorScheme =
  darkColorScheme(
    primary = VibrantPrimaryLight,
    secondary = VibrantAmber,
    tertiary = VibrantPrimary,
    background = FarmGreenDarkSurface,
    surface = Color(0xFF1B291D),
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onBackground = Color.White,
    onSurface = Color.White
  )

private val LightColorScheme =
  lightColorScheme(
    primary = VibrantPrimary,
    onPrimary = Color.White,
    primaryContainer = VibrantPrimaryContainer,
    onPrimaryContainer = VibrantTextDark,
    secondary = VibrantPillBg,
    onSecondary = VibrantPillText,
    secondaryContainer = VibrantPillBg,
    onSecondaryContainer = VibrantPillText,
    tertiary = VibrantAmber,
    onTertiary = VibrantAmberText,
    background = VibrantBackground,
    onBackground = VibrantTextDark,
    surface = VibrantSurface,
    onSurface = VibrantTextDark,
    outline = VibrantBorderLight,
    outlineVariant = VibrantBorderHeader
  )

@Composable
fun FasalSaathiTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }
      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  FasalSaathiTheme(darkTheme = darkTheme, dynamicColor = dynamicColor, content = content)
}
