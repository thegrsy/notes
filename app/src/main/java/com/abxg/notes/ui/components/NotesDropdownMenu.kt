package com.abxg.notes.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup

@Composable
fun NotesDropdownMenu (
  @DrawableRes menuIconResId: Int,
  @DrawableRes settingsIconResId: Int,
  @DrawableRes clearIconResId: Int,
  @DrawableRes qrIconResId: Int,
  modifier: Modifier = Modifier,
  iconTint: Color = Color.White,
  fontFamily: FontFamily = FontFamily.Default,
  onSettingsClick: () -> Unit = {},
  onClearClick: () -> Unit =  {},
  onQrClick: () -> Unit = {}
 ) {
  var expanded by remember { mutableStateOf(false) }

  Box(modifier = modifier) {
    IconButton(onClick = { expanded = true }) {
      Icon(
        painter = painterResource(id = menuIconResId),
        contentDescription = "Меню",
        tint = iconTint,
        modifier = Modifier.size(24.dp)
      )
    }

    if (expanded) {
      Popup(
        alignment = Alignment.TopEnd,
        onDismissRequest = { expanded = false }
      ) {
        Column(
          modifier = Modifier
            .padding(top = 4.dp)
            .width(IntrinsicSize.Max)
            .shadow(8.dp, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF151515))
            .border(1.dp, Color(0xFF252525), RoundedCornerShape(16.dp))
        ) {
          NotesMenuItem(
            text = "Стереть",
            iconResId = clearIconResId,
            fontFamily = fontFamily,
            onClick = {
              expanded = false
              onClearClick()
            }
          )

          NotesMenuItem(
            text = "QR-код",
            iconResId = qrIconResId,
            fontFamily = fontFamily,
            onClick = {
              expanded = false
              onQrClick()
            }
          )

          NotesMenuItem(
            text = "Настройки",
            iconResId = settingsIconResId,
            fontFamily = fontFamily,
            onClick = {
              expanded = false
              onSettingsClick()
            }
          )
        }
      }
    }
  }
}

@Composable
private fun NotesMenuItem(
  text: String,
  @DrawableRes iconResId: Int,
  fontFamily: FontFamily,
  onClick: () -> Unit
) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .clickable(onClick = onClick)
      .padding(horizontal = 16.dp, vertical = 14.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Icon(
      painter = painterResource(id = iconResId),
      contentDescription = null,
      tint = Color.White,
      modifier = Modifier.size(24.dp)
    )

    Text(
      text = text,
      fontFamily = fontFamily,
      fontSize = 16.sp,
      color = Color.White
    )
  }
}