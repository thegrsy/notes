package com.abxg.notes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.abxg.notes.ui.theme.NotesTheme
import com.abxg.notes.ui.theme.geistFamily
import com.abxg.notes.ui.theme.geistMonoFamily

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
  var noteText by remember { mutableStateOf("") }
  var isTextFieldFocused by remember { mutableStateOf(false) }

  Scaffold (
    modifier = modifier.fillMaxSize(),
    containerColor = Color.Black
  ) {
    innerPadding ->
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(innerPadding)
          .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        Text(
          fontSize = 24.sp,
          fontFamily = geistFamily,
          color = Color.White,
          text = "Notes",
        )

        TextField(
          modifier = Modifier
            .fillMaxWidth()
            .weight(1f)
            .onFocusChanged {
              focusState ->
                isTextFieldFocused = focusState.isFocused
            },
          shape = RoundedCornerShape(16.dp),
          textStyle = TextStyle(
            fontSize = 16.sp,
            fontFamily = geistMonoFamily
          ),
          colors = TextFieldDefaults.colors(
            unfocusedContainerColor = Color(0xFF151515),
            focusedContainerColor = Color(0xFF151515),

            unfocusedTextColor = Color.White,
            focusedTextColor = Color.White,

            cursorColor = Color(0xFFD71920),

            unfocusedPlaceholderColor = Color(0xFF909090),
            focusedPlaceholderColor = Color(0xFF909090),

            unfocusedIndicatorColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent
          ),
          placeholder = {
            if (!isTextFieldFocused) {
              Text(
                fontSize = 16.sp,
                fontFamily = geistMonoFamily,
                text = "Давайте что-нибудь запишем..."
              )
            }
          },
          value = noteText,
          onValueChange = { noteText = it }
        )

        Row(
          modifier = Modifier
            .background(
              color = Color(0xFF151515),
              shape = CircleShape
            )
            .padding(horizontal = 4.dp, vertical = 4.dp),
          horizontalArrangement = Arrangement.spacedBy(4.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          IconButton(
            onClick = { },
            modifier = Modifier
              .size(48.dp)
              .background(
                color = Color(0xFF252525),
                shape = CircleShape
              )
          ) {
            Icon(
              painter = painterResource(id = R.drawable.ic_mode),
              contentDescription = "Режим",
              tint = Color.White,
              modifier = Modifier.size(24.dp)
            )
          }

          IconButton(
            onClick = { },
            modifier = Modifier
              .size(48.dp)
              .background(
                color = Color(0xFF252525),
                shape = CircleShape
              )
          ) {
            Icon(
              painter = painterResource(id = R.drawable.ic_checkbox),
              contentDescription = "Чекбокс",
              tint = Color.White,
              modifier = Modifier.size(24.dp)
            )
          }

          IconButton(
            onClick = { },
            modifier = Modifier
              .size(48.dp)
              .background(
                color = Color(0xFF252525),
                shape = CircleShape
              )
          ) {
            Box(
              modifier = Modifier
                .size(24.dp)
                .background(Color(0xFFD71920), CircleShape),
            )
          }

          IconButton(
            onClick = { },
            modifier = Modifier
              .size(48.dp)
              .background(
                color = Color(0xFF252525),
                shape = CircleShape
              )
          ) {
            Icon(
              painter = painterResource(id = R.drawable.ic_undo),
              contentDescription = "Отменить",
              tint = Color.White,
              modifier = Modifier.size(24.dp)
            )
          }

          IconButton(
            onClick = { },
            modifier = Modifier
              .size(48.dp)
              .background(
                color = Color(0xFF252525),
                shape = CircleShape
              )
          ) {
            Icon(
              painter = painterResource(id = R.drawable.ic_redo),
              contentDescription = "Вернуть",
              tint = Color.White,
              modifier = Modifier.size(24.dp)
            )
          }

          IconButton(
            onClick = { noteText = "" },
            modifier = Modifier
              .size(48.dp)
              .background(
                color = Color(0xFF252525),
                shape = CircleShape
              )
          ) {
            Icon(
              painter = painterResource(id = R.drawable.ic_clear),
              contentDescription = "Стереть",
              tint = Color.White,
              modifier = Modifier.size(24.dp)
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