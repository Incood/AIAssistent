package com.example.aiassistant.domain.usecases.home

import androidx.paging.PagingData
import com.example.aiassistant.domain.models.Chat
import com.example.aiassistant.domain.repository.HomeRepository
import kotlinx.coroutines.flow.Flow

class GetChatsPagingUseCase(
    private val repository: HomeRepository
) {
    operator fun invoke(searchQuery: String = ""): Flow<PagingData<Chat>> {
        return repository.getChatsPaging(searchQuery)
    }
}