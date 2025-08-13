package com.kinyua_carson.vap_technologies_test.presentation.components

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor

@Composable
fun CustomTextField(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    hintText: String,
    maxLines: Int,
) {
    val contentColor = if (isSystemInDarkTheme()) Color.White else Color.Black

    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        textStyle = LocalTextStyle.current.copy(color = contentColor),
        maxLines = maxLines,
        cursorBrush = SolidColor(contentColor),
        decorationBox = {
            Box(
                modifier = modifier,
            ) {
                if (value.isEmpty()) {
                    Text(
                        text = hintText,
                        color = contentColor,
                    )
                }
                it()
            }
        },
    )
}
