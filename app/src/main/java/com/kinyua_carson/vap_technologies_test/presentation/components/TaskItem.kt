package com.kinyua_carson.vap_technologies_test.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kinyua_carson.vap_technologies_test.domain.model.Task
import com.kinyua_carson.vap_technologies_test.domain.model.toTaskUI
import com.kinyua_carson.vap_technologies_test.presentation.model.TaskUI
import com.kinyua_carson.vap_technologies_test.ui.theme.Vap_technologies_testTheme

@Composable
fun TaskItem(
    modifier: Modifier = Modifier,
    taskUI: TaskUI,
    onRadioButtonClick: () -> Unit,
    onDeleteClick: () -> Unit,
) {
//    var selected by rememberSaveable { mutableStateOf(false) }
    val contentColor = if (isSystemInDarkTheme()) Color.White else Color.Black

    Card(
        modifier =
            Modifier
                .clip(RoundedCornerShape(10.dp)),
        elevation =
            CardDefaults.elevatedCardElevation(
                defaultElevation = 8.dp,
            ),
    ) {
        Row(
            modifier =
                modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .wrapContentHeight(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                modifier = Modifier.weight(1f),
            ) {
                Text(
                    text = taskUI.title,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 18.sp,
                    color = contentColor,
                    textDecoration = if (taskUI.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
                )
                Text(
                    text = taskUI.description,
                    fontWeight = FontWeight.Normal,
                    fontSize = 14.sp,
                    textDecoration = if (taskUI.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 2,
                    color = contentColor,
                )
            }

            Column {
                IconButton(onClick = onDeleteClick) {
                    Icon(
                        imageVector = Icons.Rounded.Delete,
                        contentDescription = "Delete Task",
                        modifier = Modifier.size(22.dp),
                        tint = MaterialTheme.colorScheme.secondary,
                    )
                }
                RadioButton(
                    selected = taskUI.isCompleted,
                    onClick = {
                        onRadioButtonClick()
                    },
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun CompleteTaskItemPreview() {
    Vap_technologies_testTheme {
        TaskItem(
            modifier = Modifier.background(MaterialTheme.colorScheme.background),
            taskUI = taskUi.copy(isCompleted = true),
            onRadioButtonClick = {},
            onDeleteClick = {},
        )
    }
}

@PreviewLightDark
@Composable
private fun InCompleteTaskItemPreview() {
    Vap_technologies_testTheme {
        TaskItem(
            modifier = Modifier.background(MaterialTheme.colorScheme.background),
            taskUI = taskUi.copy(isCompleted = false),
            onRadioButtonClick = {},
            onDeleteClick = {},
        )
    }
}

internal val taskUi =
    Task(
        title = "Stand Up",
        description = "Android team stand-up",
        isCompleted = false,
    ).toTaskUI()
