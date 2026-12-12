package com.abxg.notes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.abxg.notes.ui.theme.NotesTheme
import com.abxg.notes.ui.theme.geistFamily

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
  Scaffold (
    modifier = modifier.fillMaxSize(),
    containerColor = Color.Black
  ) {
    innerPadding ->
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .padding(innerPadding)
          .padding(12.dp),
        contentAlignment = Alignment.TopCenter
      ) {
        Text(
          fontFamily = geistFamily,
          fontSize = 24.sp,
          color = Color.White,
          text = "Notes",
        )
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