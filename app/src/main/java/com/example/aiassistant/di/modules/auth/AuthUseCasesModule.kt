package com.example.aiassistant.di.modules.auth

import com.example.aiassistant.domain.repository.AuthRepository
import com.example.aiassistant.domain.repository.NetworkRepository
import com.example.aiassistant.domain.usecases.auth.SignInUseCase
import com.example.aiassistant.domain.usecases.auth.SignInWithGoogleUseCase
import com.example.aiassistant.domain.usecases.auth.SignUpUseCase
import com.example.aiassistant.domain.usecases.auth.ValidateEmailUseCase
import com.example.aiassistant.domain.usecases.auth.ValidatePasswordUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
object AuthUseCasesModule {

    @Provides
    fun provideSignInUseCase(
        authRepository: AuthRepository,
        networkRepository: NetworkRepository
    ): SignInUseCase = SignInUseCase(authRepository, networkRepository)

    @Provides
    fun provideSignInWithGoogleUseCase(
        authRepository: AuthRepository,
        networkRepository: NetworkRepository
    ): SignInWithGoogleUseCase = SignInWithGoogleUseCase(authRepository, networkRepository)

    @Provides
    fun provideSignUpUseCase(
        authRepository: AuthRepository,
        networkRepository: NetworkRepository
    ): SignUpUseCase = SignUpUseCase(authRepository, networkRepository)

    @Provides
    fun provideValidateEmailUseCase(): ValidateEmailUseCase = ValidateEmailUseCase()

    @Provides
    fun provideValidatePasswordUseCase(): ValidatePasswordUseCase = ValidatePasswordUseCase()
}