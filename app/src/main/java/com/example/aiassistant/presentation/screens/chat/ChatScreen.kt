package com.example.aiassistant.presentation.screens.chat

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.aiassistant.presentation.screens.chat.components.AiAssistantInput
import com.example.aiassistant.presentation.screens.chat.components.AiAssistantMessage
import com.example.aiassistant.presentation.screens.chat.components.AiAssistantTopBar

@Composable
fun ChatScreen(
    chatId: String,
    viewModel: ChatViewModel = hiltViewModel(),
    onBackClick: () -> Unit,
) {
    val messages by viewModel.messages.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val title by viewModel.title.collectAsState()

    val lazyListState = rememberLazyListState()
    var inputText by remember { mutableStateOf("") }

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            lazyListState.animateScrollToItem(messages.size - 1)
        }
    }

    LaunchedEffect(chatId) {
        viewModel.loadChat(chatId)
    }

    Scaffold(
        topBar = {
            AiAssistantTopBar(
                title = title,
                isLightTheme = true,
                onClearChat = { viewModel.clearChat() },
                onBackClick = onBackClick,
                modifier = Modifier.statusBarsPadding()
            )
        },
        bottomBar = {
            AiAssistantInput(
                value = inputText,
                onValueChange = { inputText = it },
                onSendClick = {
                    if (inputText.isNotBlank()) {
                        viewModel.sendMessage(inputText)
                        inputText = ""
                    }
                },
                isEnabled = !isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .imePadding()
            )
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            state = lazyListState
        ) {
            items(messages, key = { it.id }) { message ->
                AiAssistantMessage(
                    modifier = Modifier.padding(vertical = 4.dp),
                    message = message,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ChatWithMessagesStatePreview() {
    ChatScreen(
        chatId = "",
        viewModel = hiltViewModel(),
        onBackClick = {}
    )
}