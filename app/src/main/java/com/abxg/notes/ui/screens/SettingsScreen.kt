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

@Composable
fun SettingsScreen(
  @DrawableRes backIconResId: Int,
  fontFamily: FontFamily = FontFamily.Default,
  innerPadding: PaddingValues = PaddingValues(0.dp),
  onBackClick: () -> Unit = {}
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
  }
}