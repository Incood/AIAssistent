package com.example.aiassistant.presentation.screens.chat.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aiassistant.R

@Composable
fun AiAssistantInput(
    value: String,
    onValueChange: (String) -> Unit,
    onSendClick: (String) -> Unit,
    isEnabled: Boolean = true,
    modifier: Modifier = Modifier
) {
    var currentText by remember { mutableStateOf(value) }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AiAssistantTextField(
            modifier = Modifier.weight(1f),
            value = currentText,
            onValueChange = {
                currentText = it
                onValueChange(it)
            },
            isEnabled = isEnabled,
            onClearClick = {
                currentText = ""
                onValueChange("")
            }
        )

        Spacer(modifier = Modifier.width(8.dp))

        Box(
            modifier = Modifier
                .background(
                    color = if (currentText.isNotBlank() && isEnabled) {
                        colorResource(R.color.drop_filling_color)
                    } else {
                        colorResource(R.color.text_hint_grey)
                    },
                    shape = RoundedCornerShape(12.dp),
                )
                .clickable(
                    enabled = currentText.isNotBlank() && isEnabled,
                    onClick = {
                        onSendClick(currentText)
                        currentText = ""
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                modifier = Modifier.padding(16.dp),
                painter = painterResource(R.drawable.ic_send),
                contentDescription = stringResource(R.string.send_message),
                tint = Color.White,
            )
        }
    }
}

@Composable
fun AiAssistantTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    onClearClick: () -> Unit = {},
) {
    BasicTextField(
        modifier = modifier
            .background(Color.White, RoundedCornerShape(12.dp))
            .border(
                width = 1.dp,
                color = Color(0x0F000000),
                shape = RoundedCornerShape(12.dp)
            )
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp),
        value = value,
        onValueChange = onValueChange,
        enabled = isEnabled,
        textStyle = TextStyle(
            color = Color.Black,
            fontSize = 16.sp
        ),
        cursorBrush = SolidColor(colorResource(R.color.drop_filling_color)),
        decorationBox = { innerTextField ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.CenterStart
                ) {
                    if (value.isEmpty()) {
                        Text(
                            text = stringResource(R.string.type_message_hint),
                            color = Color.Gray,
                            fontSize = 16.sp
                        )
                    }
                    innerTextField()
                }

                if (value.isNotEmpty() && isEnabled) {
                    Icon(
                        modifier = Modifier
                            .size(20.dp)
                            .clickable { onClearClick() }
                            .padding(4.dp),
                        imageVector = Icons.Default.Clear,
                        contentDescription = stringResource(R.string.clear_input_field),
                        tint = Color.Gray
                    )
                }
            }
        },
    )
}

@Preview(backgroundColor = 0xFFF8F9FA, showBackground = true)
@Composable
private fun AiAssistantInputPreview() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(Color(0xFFF8F9FA))
    ) {
        AiAssistantInput(
            value = "",
            onValueChange = {},
            onSendClick = {},
            isEnabled = true,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Preview(backgroundColor = 0xFFF8F9FA, showBackground = true)
@Composable
private fun AiAssistantInputWithTextPreview() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(Color(0xFFF8F9FA))
    ) {
        AiAssistantInput(
            value = "Привет, как дела?",
            onValueChange = {},
            onSendClick = {},
            isEnabled = true,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}