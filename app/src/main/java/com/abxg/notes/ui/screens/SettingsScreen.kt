package com.abxg.notes.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.abxg.notes.ui.components.SettingsRow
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
      .padding(12.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    Box(
      modifier = Modifier.fillMaxWidth()
    ) {
      IconButton(
        onClick = onBackClick,
        modifier = Modifier.align(Alignment.CenterStart)
      ) {
        Icon(
          painter = painterResource(id = backIconResId),
          contentDescription = "Назад",
          tint = Color.White,
          modifier = Modifier.size(24.dp)
        )
      }

      Text(
        fontSize = 24.sp,
        fontFamily = fontFamily,
        color = Color.White,
        text = "Settings",
        modifier = Modifier.align(Alignment.Center)
      )
    }

    SettingsSection(
      title = "Common",
      fontFamily = fontFamily,
      topRow = {
        SettingsRow(
          "Language",
          it,
          languageIconResId,
          fontFamily,
          onLanguageClick
        )
      },
      bottomRow = {
        SettingsRow(
          "Theme",
          it,
          themeIconResId,
          fontFamily,
          onThemeClick
        )
      }
    )

    SettingsSection(
      title = "Contacts",
      fontFamily = fontFamily,
      topRow = {
        SettingsRow(
          "Telegram",
          it,
          telegramIconResId,
          fontFamily,
          onTelegramClick
        )
      },
      bottomRow = {
        SettingsRow(
          "GitHub",
          it,
          githubIconResId,
          fontFamily,
          onGithubClick
        )
      }
    )

    SettingsSection(
      title = "About",
      fontFamily = fontFamily,
      topRow = {
        SettingsRow(
          "Version 1.0",
          it,
          fontFamily = fontFamily,
        )
      },
      bottomRow = {
        SettingsRow(
          "©abxg",
          it,
          fontFamily = fontFamily,
        )
      }
    )
  }
}