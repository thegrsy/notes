package com.abxg.notes.ui.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.abxg.notes.ui.theme.geistMonoFamily

@Composable
fun NoteTextField(
  value: String,
  onValueChange: (String) -> Unit,
  modifier: Modifier = Modifier,
  placeholderText: String
) {
  TextField(
    value = value,
    onValueChange = onValueChange,
    modifier = modifier,
    placeholder = {
      Text(text = placeholderText)
    },
    shape = RoundedCornerShape(16.dp),
    colors = TextFieldDefaults.colors(
      unfocusedIndicatorColor = Color.Transparent,
      focusedIndicatorColor = Color.Transparent
    ),
    textStyle = TextStyle(
      fontSize = 16.sp,
      fontFamily = geistMonoFamily
    )
  )
}