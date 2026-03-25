package com.example.aiassistant.data.datasource.home

import androidx.paging.PagingSource
import com.example.aiassistant.data.database.dbo.ChatDbo

interface ChatLocalDataSource {
    fun getChatsPaging(query: String): PagingSource<Int, ChatDbo>
    suspend fun insertChat(chat: ChatDbo)
    suspend fun deleteChat(chatId: String)
}