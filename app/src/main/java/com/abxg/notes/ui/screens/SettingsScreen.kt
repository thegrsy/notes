package com.abxg.notes.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.abxg.notes.ui.components.ScreenTopBar
import com.abxg.notes.ui.components.SettingsSection

@Composable
fun SettingsScreen(
  @DrawableRes backIconResId: Int,
  @DrawableRes languageIconResId: Int,
  @DrawableRes themeIconResId: Int,
  @DrawableRes telegramIconResId: Int,
  @DrawableRes githubIconResId: Int,
  fontFamily: FontFamily = FontFamily.Default,
  innerPadding: PaddingValues = PaddingValues(0.dp),
  onBackClick: () -> Unit = {},
  onLanguageClick: () -> Unit = {},
  onThemeClick: () -> Unit = {},
  onTelegramClick: () -> Unit = {},
  onGithubClick: () -> Unit = {}
) {
  Column(
    modifier = Modifier
      .fillMaxSize()
      .padding(innerPadding)
      .padding(12.dp)
      .verticalScroll(rememberScrollState()),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    ScreenTopBar(
      title = "Settings",
      backIconResId = backIconResId,
      fontFamily = fontFamily,
      onBackClick = onBackClick
    )

    SettingsSection(
      title = "Common",
      topText = "Language",
      bottomText = "Theme",
      topIconResId = languageIconResId,
      bottomIconResId = themeIconResId,
      fontFamily = fontFamily,
      onTopClick = onLanguageClick,
      onBottomClick = onThemeClick
    )

    SettingsSection(
      title = "Contacts",
      topText = "Telegram",
      bottomText = "GitHub",
      topIconResId = telegramIconResId,
      bottomIconResId = githubIconResId,
      fontFamily = fontFamily,
      onTopClick = onTelegramClick,
      onBottomClick = onGithubClick
    )

    SettingsSection(
      title = "About",
      topText = "Version 1.0",
      bottomText = "©abxg",
      fontFamily = fontFamily
    )
  }
}