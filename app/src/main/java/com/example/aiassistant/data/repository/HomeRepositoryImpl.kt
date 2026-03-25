package com.example.aiassistant.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.example.aiassistant.data.datasource.home.ChatLocalDataSource
import com.example.aiassistant.data.mapper.toDomain
import com.example.aiassistant.data.mapper.toEntity
import com.example.aiassistant.domain.models.Chat
import com.example.aiassistant.domain.repository.HomeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Date
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HomeRepositoryImpl @Inject constructor(
    private val localDataSource: ChatLocalDataSource
) : HomeRepository {

    override fun getChatsPaging(searchQuery: String): Flow<PagingData<Chat>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false,
                initialLoadSize = 40
            ),
            pagingSourceFactory = {
                localDataSource.getChatsPaging(searchQuery)
            }
        ).flow.map { pagingData ->
            pagingData.map { dbo -> dbo.toDomain() }
        }
    }

    override suspend fun createChat(title: String): Result<Chat> {
        return try {
            val now = Date()
            val chat = Chat(
                id = generateChatId(),
                title = title,
                previewText = "Start a new conversation...",
                createdAt = now,
                updatedAt = now,
                unreadCount = 0
            )
            localDataSource.insertChat(chat.toEntity())
            Result.success(chat)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteChat(chatId: String): Result<Unit> {
        return try {
            localDataSource.deleteChat(chatId)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun generateChatId(): String {
        return "${System.currentTimeMillis()}-${(1..1000).random()}"
    }
}