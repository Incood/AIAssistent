package com.example.aiassistant.di.modules.home

import com.example.aiassistant.data.datasource.home.ChatLocalDataSource
import com.example.aiassistant.data.datasource.home.ChatLocalDataSourceImpl
import com.example.aiassistant.data.repository.HomeRepositoryImpl
import com.example.aiassistant.data.repository.TokenRepositoryImpl
import com.example.aiassistant.domain.repository.HomeRepository
import com.example.aiassistant.domain.repository.TokenRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class HomeModule {

    @Binds
    @Singleton
    abstract fun bindChatLocalDataSource(
        chatLocalDataSourceImpl: ChatLocalDataSourceImpl
    ): ChatLocalDataSource

    @Binds
    @Singleton
    abstract fun bindHomeRepository(
        homeRepositoryImpl: HomeRepositoryImpl
    ): HomeRepository

    @Binds
    @Singleton
    abstract fun bindTokenRepository(
        tokenRepositoryImpl: TokenRepositoryImpl
    ): TokenRepository
}