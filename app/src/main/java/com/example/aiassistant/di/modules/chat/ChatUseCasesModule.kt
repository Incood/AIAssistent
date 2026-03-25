package com.example.aiassistant.di.modules.chat

import com.example.aiassistant.domain.repository.ChatRepository
import com.example.aiassistant.domain.usecases.chat.DeleteAllMessagesUseCase
import com.example.aiassistant.domain.usecases.chat.GetChatByIdUseCase
import com.example.aiassistant.domain.usecases.chat.GetMessagesUseCase
import com.example.aiassistant.domain.usecases.chat.SendMessageUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
object ChatUseCasesModule {

    @Provides
    fun provideGetMessagesUseCase(
        repository: ChatRepository
    ): GetMessagesUseCase = GetMessagesUseCase(repository)

    @Provides
    fun provideGetChatByIdUseCase(
        repository: ChatRepository
    ): GetChatByIdUseCase = GetChatByIdUseCase(repository)

    @Provides
    fun provideSendMessageUseCase(
        repository: ChatRepository
    ): SendMessageUseCase = SendMessageUseCase(repository)

    @Provides
    fun provideDeleteAllMessagesUseCase(
        repository: ChatRepository
    ): DeleteAllMessagesUseCase = DeleteAllMessagesUseCase(repository)
}