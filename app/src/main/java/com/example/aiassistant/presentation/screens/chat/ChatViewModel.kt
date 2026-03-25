package com.example.aiassistant.presentation.screens.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aiassistant.domain.models.Message
import com.example.aiassistant.domain.models.MessageRole
import com.example.aiassistant.domain.repository.ChatRepository
import com.example.aiassistant.domain.usecases.chat.DeleteAllMessagesUseCase
import com.example.aiassistant.domain.usecases.chat.GetChatByIdUseCase
import com.example.aiassistant.domain.usecases.chat.GetMessagesUseCase
import com.example.aiassistant.domain.usecases.chat.SendMessageUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val getMessagesUseCase: GetMessagesUseCase,
    private val getChatByIdUseCase: GetChatByIdUseCase,
    private val sendMessageUseCase: SendMessageUseCase,
    private val deleteAllMessagesUseCase: DeleteAllMessagesUseCase,
) : ViewModel() {

    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    val messages: StateFlow<List<Message>> = _messages.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _title = MutableStateFlow("")
    val title: StateFlow<String> = _title.asStateFlow()

    private var currentChatId: String? = null

    fun loadChat(chatId: String) {
        if (currentChatId == chatId) return
        currentChatId = chatId

        viewModelScope.launch {
            getChatByIdUseCase(chatId)?.let { chat ->
                _title.value = chat.title
            }
        }

        viewModelScope.launch {
            getMessagesUseCase(chatId)
                .collect { messages ->
                    _messages.value = messages
                }
        }
    }

    fun sendMessage(content: String) {
        val chatId = currentChatId ?: return

        viewModelScope.launch {
            try {
                _isLoading.value = true

                sendMessageUseCase(
                    chatId = chatId,
                    content = content,
                    role = MessageRole.USER
                )

            } catch (e: Exception) {
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearChat() {
        viewModelScope.launch {
            currentChatId?.let { chatId ->
                deleteAllMessagesUseCase(chatId)
            }
        }
    }
}