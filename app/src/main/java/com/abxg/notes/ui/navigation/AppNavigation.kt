package com.abxg.notes.ui.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.abxg.notes.R
import com.abxg.notes.ui.screens.LanguageScreen
import com.abxg.notes.ui.screens.NotesScreen
import com.abxg.notes.ui.screens.QrScreen
import com.abxg.notes.ui.screens.SettingsScreen
import com.abxg.notes.ui.screens.ThemeScreen
import com.abxg.notes.ui.theme.geistFamily

private enum class AppScreen {
  Notes, Settings, Qr, Language, Theme
}

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
  var text by remember { mutableStateOf("") }
  var currentScreen by remember { mutableStateOf(AppScreen.Notes) }

  BackHandler(enabled = currentScreen != AppScreen.Notes) {
    currentScreen = when (currentScreen) {
      AppScreen.Language, AppScreen.Theme -> AppScreen.Settings
      else -> AppScreen.Notes
    }
  }

  Scaffold(
    modifier = modifier.fillMaxSize(),
    containerColor = Color.Black
  ) { innerPadding ->
    when (currentScreen) {
      AppScreen.Notes -> NotesScreen(
        text = text,
        onTextChange = { text = it },
        fontFamily = geistFamily,
        innerPadding = innerPadding,
        onQrClick = { currentScreen = AppScreen.Qr },
        onSettingsClick = { currentScreen = AppScreen.Settings }
      )

      AppScreen.Settings -> SettingsScreen(
        backIconResId = R.drawable.ic_back,
        languageIconResId = R.drawable.ic_language,
        themeIconResId = R.drawable.ic_theme,
        telegramIconResId = R.drawable.ic_telegram,
        githubIconResId = R.drawable.ic_github,
        fontFamily = geistFamily,
        innerPadding = innerPadding,
        onBackClick = { currentScreen = AppScreen.Notes },
        onLanguageClick = { currentScreen = AppScreen.Language },
        onThemeClick = { currentScreen = AppScreen.Theme }
      )

      AppScreen.Language -> LanguageScreen(
        backIconResId = R.drawable.ic_back,
        fontFamily = geistFamily,
        innerPadding = innerPadding,
        onBackClick = { currentScreen = AppScreen.Settings }
      )

      AppScreen.Theme -> ThemeScreen(
        backIconResId = R.drawable.ic_back,
        fontFamily = geistFamily,
        innerPadding = innerPadding,
        onBackClick = { currentScreen = AppScreen.Settings }
      )

      AppScreen.Qr -> QrScreen(
        backIconResId = R.drawable.ic_back,
        fontFamily = geistFamily,
        innerPadding = innerPadding,
        onBackClick = { currentScreen = AppScreen.Notes }
      )
    }
  }
}