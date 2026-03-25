package com.example.aiassistant.presentation.screens.home.state

import androidx.paging.PagingData
import com.example.aiassistant.domain.models.Chat
import kotlinx.coroutines.flow.Flow

data class HomeUiState(
    val pagingChats: Flow<PagingData<Chat>>? = null,
    val searchQuery: String = "",
    val isSearchActive: Boolean = false,
    val isLoading: Boolean = false,
    val showCreateChatDialog: Boolean = false,
    val error: String? = null
)