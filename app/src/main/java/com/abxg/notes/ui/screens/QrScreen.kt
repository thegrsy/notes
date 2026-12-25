package com.abxg.notes.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.abxg.notes.ui.components.ScreenTopBar

@Composable
fun QrScreen(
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
    ScreenTopBar(
      "QR-code",
      backIconResId,
      fontFamily,
      onBackClick
    )
  }
}