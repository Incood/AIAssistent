package com.example.aiassistant.presentation.screens.chat.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aiassistant.R

@Composable
fun AiAssistantTopBar(
    title: String,
    isLightTheme: Boolean,
    onClearChat: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val iconColor = if (isLightTheme) Color.Black else Color.White
    val textColor = if (isLightTheme) Color.Black else Color.White
    var showDropMenu by remember { mutableStateOf(false) }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            modifier = Modifier
                .padding(start = 14.dp, top = 12.dp, bottom = 12.dp)
                .clickable { onBackClick() },
            painter = painterResource(R.drawable.ic_back),
            tint = iconColor,
            contentDescription = stringResource(R.string.back),
        )

        Text(
            text = title,
            color = textColor,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1
        )

        Box {
            Icon(
                painter = painterResource(R.drawable.ic_group),
                tint = iconColor,
                contentDescription = stringResource(R.string.menu),
                modifier = Modifier
                    .padding(end = 20.dp)
                    .clickable { showDropMenu = true },
            )

            DropdownMenu(
                expanded = showDropMenu,
                onDismissRequest = { showDropMenu = false }
            ) {
                DropdownMenuItem(
                    text = { Text(stringResource(R.string.clear_chat)) },
                    onClick = {
                        onClearChat()
                        showDropMenu = false
                    },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_clear),
                            contentDescription = null
                        )
                    }
                )
            }
        }
    }
}

@Preview(backgroundColor = 0xFFFFFFFF, showBackground = true)
@Composable
private fun AiAssistantTopBarPreview() {
    AiAssistantTopBar(
        title = stringResource(R.string.ai_assistent_title),
        isLightTheme = true,
        onClearChat = {},
        onBackClick = {}
    )
}

@Preview(backgroundColor = 0xFF000000, showBackground = true)
@Composable
private fun AiAssistantTopBarDarkPreview() {
    AiAssistantTopBar(
        title = stringResource(R.string.ai_assistent_title),
        isLightTheme = false,
        onClearChat = {},
        onBackClick = {}
    )
}