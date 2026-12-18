package com.abxg.notes.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.abxg.notes.R

@Composable
private fun ToolbarButton(
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  content: @Composable () -> Unit
) {
  IconButton(
    onClick = onClick,
    modifier = modifier
      .size(48.dp)
      .background(
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = CircleShape
      ),
    content = content
  )
}

@Composable
private fun ToolbarIconButton(
  @DrawableRes iconRes: Int,
  contentDescription: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  ToolbarButton(
    onClick = onClick,
    modifier = modifier
  ) {
    Icon(
      painter = painterResource(id = iconRes),
      contentDescription = contentDescription,
      tint = MaterialTheme.colorScheme.onSurface,
      modifier = Modifier.size(24.dp)
    )
  }
}

@Composable
fun ToolBar(
  modifier: Modifier = Modifier,
  onClearClick: () -> Unit,
  onModeClick: () -> Unit = {},
  onCheckboxClick: () -> Unit = {},
  onMarkClick: () -> Unit = {},
  onUndoClick: () -> Unit = {},
  onRedoClick: () -> Unit = {},
) {
  Row(
    modifier = modifier
      .background(
        color = MaterialTheme.colorScheme.surface,
        shape = CircleShape
      )
      .padding(4.dp),
    horizontalArrangement = Arrangement.spacedBy(4.dp),
    verticalAlignment = Alignment.CenterVertically
  ) {
    ToolbarIconButton(
      iconRes = R.drawable.ic_view,
      contentDescription = "Режим",
      onClick = onModeClick
    )

    ToolbarIconButton(
      iconRes = R.drawable.ic_checkbox,
      contentDescription = "Чекбокс",
      onClick = onCheckboxClick
    )

    ToolbarButton(
      onClick = onMarkClick
    ) {
      Box(
        modifier = Modifier
          .size(24.dp)
          .background(MaterialTheme.colorScheme.primary, CircleShape)
      )
    }

    ToolbarIconButton(
      iconRes = R.drawable.ic_undo,
      contentDescription = "Отменить",
      onClick = onUndoClick
    )

    ToolbarIconButton(
      iconRes = R.drawable.ic_redo,
      contentDescription = "Вернуть",
      onClick = onRedoClick
    )

    ToolbarIconButton(
      iconRes = R.drawable.ic_clear,
      contentDescription = "Стереть",
      onClick = onClearClick
    )
  }
}
