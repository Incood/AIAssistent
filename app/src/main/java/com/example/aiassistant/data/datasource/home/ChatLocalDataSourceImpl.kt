package com.example.aiassistant.data.datasource.home

import androidx.paging.PagingSource
import com.example.aiassistant.data.database.AppDatabase
import com.example.aiassistant.data.database.dao.ChatDao
import com.example.aiassistant.data.database.dbo.ChatDbo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChatLocalDataSourceImpl @Inject constructor(
    private val database: AppDatabase
) : ChatLocalDataSource {

    private val chatDao = database.chatDao()

    override fun getChatsPaging(query: String): PagingSource<Int, ChatDbo> {
        return chatDao.getChatsPaging(query)
    }

    override suspend fun insertChat(chat: ChatDbo) {
        chatDao.insertChat(chat)
    }

    override suspend fun deleteChat(chatId: String) {
        chatDao.deleteChatById(chatId)
    }
}