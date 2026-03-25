package com.example.aiassistant.di.modules.home

import com.example.aiassistant.domain.repository.HomeRepository
import com.example.aiassistant.domain.repository.TokenRepository
import com.example.aiassistant.domain.usecases.home.CreateChatUseCase
import com.example.aiassistant.domain.usecases.home.DeleteChatUseCase
import com.example.aiassistant.domain.usecases.home.GetChatsPagingUseCase
import com.example.aiassistant.domain.usecases.home.GetTokenUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
object HomeUseCasesModule {

    @Provides
    fun provideGetTokenUseCase(
        tokenRepository: TokenRepository
    ): GetTokenUseCase = GetTokenUseCase(tokenRepository)

    @Provides
    fun provideGetChatsPagingUseCase(
        repository: HomeRepository
    ): GetChatsPagingUseCase = GetChatsPagingUseCase(repository)

    @Provides
    fun provideCreateChatUseCase(
        repository: HomeRepository
    ): CreateChatUseCase = CreateChatUseCase(repository)

    @Provides
    fun provideDeleteChatUseCase(
        repository: HomeRepository
    ): DeleteChatUseCase = DeleteChatUseCase(repository)
}