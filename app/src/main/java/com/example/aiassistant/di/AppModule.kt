package com.example.aiassistant.di

import com.example.aiassistant.di.modules.DatabaseModule
import com.example.aiassistant.di.modules.home.HomeModule
import com.example.aiassistant.di.modules.auth.AuthModule
import com.example.aiassistant.di.modules.auth.AuthUseCasesModule
import com.example.aiassistant.di.modules.chat.ChatModule
import com.example.aiassistant.di.modules.chat.ChatUseCasesModule
import com.example.aiassistant.di.modules.home.HomeUseCasesModule
import com.example.aiassistant.di.modules.network.CoreModule
import com.example.aiassistant.di.modules.network.NetworkModule
import com.example.aiassistant.di.modules.profile.ProfileModule
import com.example.aiassistant.di.modules.profile.ProfileUseCasesModule
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module(
    includes = [
        DatabaseModule::class,
        NetworkModule::class,
        CoreModule::class,
        AuthModule::class,
        AuthUseCasesModule::class,
        HomeModule::class,
        HomeUseCasesModule::class,
        ChatModule::class,
        ChatUseCasesModule::class,
        ProfileModule::class,
        ProfileUseCasesModule::class
    ]
)
@InstallIn(SingletonComponent::class)
object AppModule