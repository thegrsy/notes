package com.abxg.notes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.abxg.notes.ui.components.NoteTextField
import com.abxg.notes.ui.components.NotesDropdownMenu
import com.abxg.notes.ui.components.ToolBar
import com.abxg.notes.ui.screens.QrScreen
import com.abxg.notes.ui.screens.SettingsScreen
import com.abxg.notes.ui.theme.NotesTheme
import com.abxg.notes.ui.theme.geistFamily

private enum class AppScreen {
  Notes, Settings, Qr
}
class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      NotesTheme {
        HomePage()
      }
    }
  }
}

@Composable
fun HomePage(modifier: Modifier = Modifier) {
  var text by remember { mutableStateOf("") }
  var currentScreen by remember { mutableStateOf(AppScreen.Notes) }

  BackHandler(enabled = currentScreen != AppScreen.Notes) {
    currentScreen = AppScreen.Notes
  }

  Scaffold (
    modifier = modifier.fillMaxSize(),
    containerColor = Color.Black
  ) {
    innerPadding ->
    when (currentScreen) {
      AppScreen.Settings -> {
        SettingsScreen(
          backIconResId = R.drawable.ic_back,
          languageIconResId = R.drawable.ic_language,
          themeIconResId = R.drawable.ic_theme,
          telegramIconResId = R.drawable.ic_telegram,
          githubIconResId = R.drawable.ic_github,
          fontFamily = geistFamily,
          innerPadding = innerPadding,
          onBackClick = { currentScreen = AppScreen.Notes }
        )
      }

      AppScreen.Qr -> {
        QrScreen(
          backIconResId = R.drawable.ic_back,
          fontFamily = geistFamily,
          innerPadding = innerPadding,
          onBackClick = { currentScreen = AppScreen.Notes }
        )
      }

      AppScreen.Notes -> {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(innerPadding)
            .padding(12.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Box(
            modifier = Modifier.fillMaxWidth()
          ) {
            Text(
              fontSize = 24.sp,
              fontFamily = geistFamily,
              color = Color.White,
              text = "Notes",
              modifier = Modifier.align(Alignment.Center)
            )

            NotesDropdownMenu(
              menuIconResId = R.drawable.ic_menu,
              clearIconResId = R.drawable.ic_clear,
              settingsIconResId = R.drawable.ic_settings,
              qrIconResId = R.drawable.ic_qr_code,
              onClearClick = { text = "" },
              onQrClick = { currentScreen = AppScreen.Qr },
              onSettingsClick = { currentScreen = AppScreen.Settings },
              fontFamily = geistFamily,
              modifier = Modifier.align(Alignment.CenterEnd)
            )
          }

          NoteTextField(
            value = text,
            onValueChange = { text = it },
            placeholderText = "Давайте что-нибудь запишем...",
            modifier = Modifier
              .fillMaxWidth()
              .weight(1f)
          )

          ToolBar(
            onClearClick = { text = "" }
          )
        }
      }
    }
  }
}

@Preview(showBackground = true)
@Composable
fun HomePagePreview() {
  NotesTheme {
    HomePage()
  }
}