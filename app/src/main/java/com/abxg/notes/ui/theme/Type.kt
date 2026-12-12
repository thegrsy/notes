package com.abxg.notes.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.sp

import com.abxg.notes.R

val fontProvider = GoogleFont.Provider(
  providerAuthority = "com.google.android.gms.fonts",
  providerPackage = "com.google.android.gms",
  certificates = R.array.com_google_android_gms_fonts_certs
)

val geistFont = GoogleFont("Geist")
val geistMonoFont = GoogleFont("Geist Mono")

val geistFamily = FontFamily(
  Font(googleFont = geistFont, fontProvider = fontProvider, weight = FontWeight.Normal),
  Font(googleFont = geistFont, fontProvider = fontProvider, weight = FontWeight.Normal),
  Font(googleFont = geistFont, fontProvider = fontProvider, weight = FontWeight.Normal),
)

val geistMonoFamily = FontFamily(
  Font(googleFont = geistMonoFont, fontProvider = fontProvider, weight = FontWeight.Normal),
  Font(googleFont = geistMonoFont, fontProvider = fontProvider, weight = FontWeight.Normal),
  Font(googleFont = geistMonoFont, fontProvider = fontProvider, weight = FontWeight.Normal),
)

val Typography = Typography(
  bodyLarge = TextStyle(
    fontFamily = FontFamily.Default,
    fontWeight = FontWeight.Normal,
    fontSize = 16.sp,
    lineHeight = 24.sp,
    letterSpacing = 0.5.sp
  )
)