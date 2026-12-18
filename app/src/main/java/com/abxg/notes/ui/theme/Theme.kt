package com.abxg.notes.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
  background = BackgroundDark,
  surface = SurfaceDark,
  surfaceContainerHighest = SurfaceDark,
  surfaceVariant = SurfaceVariantDark,
  onBackground = PrimaryTextDark,
  onSurface = PrimaryTextDark,
  onSurfaceVariant = SecondaryTextDark,
  primary = AccentRed
)

private val LightColorScheme = lightColorScheme(
  background = BackgroundLight,
  surface = SurfaceLight,
  surfaceContainerHighest = SurfaceDark,
  surfaceVariant = SurfaceVariantLight,
  onBackground = PrimaryTextLight,
  onSurface = PrimaryTextLight,
  onSurfaceVariant = SecondaryTextLight,
  primary = AccentRed
)

@Composable
fun NotesTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}