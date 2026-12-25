package com.abxg.notes.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsSection(
  title: String,
  topText: String,
  bottomText: String,
  @DrawableRes topIconResId: Int? = null,
  @DrawableRes bottomIconResId: Int? = null,
  fontFamily: FontFamily = FontFamily.Default,
  onTopClick: () -> Unit = {},
  onBottomClick: () -> Unit = {}
) {
  val topShape = RoundedCornerShape(
    topStart = 16.dp,
    topEnd = 16.dp,
    bottomStart = 4.dp,
    bottomEnd = 4.dp
  )
  val bottomShape = RoundedCornerShape(
    topStart = 4.dp,
    topEnd = 4.dp,
    bottomStart = 16.dp,
    bottomEnd = 16.dp
  )

  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(8.dp)
  ) {
    Text(
      text = title,
      fontFamily = fontFamily,
      fontSize = 16.sp,
      color = Color.White,
      modifier = Modifier.padding(start = 4.dp)
    )

    Column(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
      SettingsRow(
        text = topText,
        shape = topShape,
        iconResId = topIconResId,
        fontFamily = fontFamily,
        onClick = onTopClick
      )
      SettingsRow(
        text = bottomText,
        shape = bottomShape,
        iconResId = bottomIconResId,
        fontFamily = fontFamily,
        onClick = onBottomClick
      )
    }
  }
}

@Composable
private fun SettingsRow(
  text: String,
  shape: Shape,
  @DrawableRes iconResId: Int? = null,
  fontFamily: FontFamily = FontFamily.Default,
  onClick: () -> Unit = {}
) {
  Surface(
    shape = shape,
    color = Color(0xFF151515),
    modifier = Modifier.fillMaxWidth()
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .clickable(onClick = onClick)
        .padding(horizontal = 16.dp, vertical = 16.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      if (iconResId != null) {
        Icon(
          painter = painterResource(id = iconResId),
          contentDescription = null,
          tint = Color.White,
          modifier = Modifier.size(24.dp)
        )
      }

      Text(
        text = text,
        fontFamily = fontFamily,
        fontSize = 16.sp,
        color = Color.White
      )
    }
  }
}