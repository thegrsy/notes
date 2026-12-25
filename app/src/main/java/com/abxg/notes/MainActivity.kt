package com.abxg.notes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.abxg.notes.ui.navigation.AppNavigation
import com.abxg.notes.ui.theme.NotesTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      NotesTheme {
        AppNavigation()
      }
    }
  }
}