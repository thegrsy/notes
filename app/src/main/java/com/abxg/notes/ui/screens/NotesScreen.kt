package com.abxg.notes.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.abxg.notes.R
import com.abxg.notes.ui.components.NoteTextField
import com.abxg.notes.ui.components.NotesDropdownMenu
import com.abxg.notes.ui.components.ToolBar

@Composable
fun NotesScreen(
  text: String,
  onTextChange: (String) -> Unit,
  fontFamily: FontFamily = FontFamily.Default,
  innerPadding: PaddingValues = PaddingValues(0.dp),
  onQrClick: () -> Unit,
  onSettingsClick: () -> Unit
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
      Text(
        fontSize = 24.sp,
        fontFamily = fontFamily,
        color = Color.White,
        text = "Notes",
        modifier = Modifier.align(Alignment.Center)
      )

      NotesDropdownMenu(
        menuIconResId = R.drawable.ic_menu,
        clearIconResId = R.drawable.ic_clear,
        settingsIconResId = R.drawable.ic_settings,
        qrIconResId = R.drawable.ic_qr_code,
        onClearClick = { onTextChange("") },
        onQrClick = onQrClick,
        onSettingsClick = onSettingsClick,
        fontFamily = fontFamily,
        modifier = Modifier.align(Alignment.CenterEnd)
      )
    }

    NoteTextField(
      value = text,
      onValueChange = onTextChange,
      placeholderText = "Давайте что-нибудь запишем...",
      modifier = Modifier
        .fillMaxWidth()
        .weight(1f)
    )

    ToolBar(
      onClearClick = { onTextChange("") }
    )
  }
}