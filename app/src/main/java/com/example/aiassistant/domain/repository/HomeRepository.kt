package com.example.aiassistant.domain.repository

import androidx.paging.PagingData
import com.example.aiassistant.domain.models.Chat
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
    fun getChatsPaging(searchQuery: String = ""): Flow<PagingData<Chat>>
    suspend fun createChat(title: String): Result<Chat>
    suspend fun deleteChat(chatId: String): Result<Unit>
}