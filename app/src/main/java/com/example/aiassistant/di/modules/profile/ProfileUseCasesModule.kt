package com.example.aiassistant.di.modules.profile

import com.example.aiassistant.domain.repository.ProfileRepository
import com.example.aiassistant.domain.usecases.profile.GetCurrentUserUseCase
import com.example.aiassistant.domain.usecases.profile.SignOutUseCase
import com.example.aiassistant.domain.usecases.profile.UpdateUserProfileUseCase
import com.example.aiassistant.domain.usecases.profile.UploadProfileImageUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
object ProfileUseCasesModule {

    @Provides
    fun provideGetCurrentUserUseCase(
        profileRepository: ProfileRepository
    ): GetCurrentUserUseCase = GetCurrentUserUseCase(profileRepository)

    @Provides
    fun provideSignOutUseCase(
        profileRepository: ProfileRepository
    ): SignOutUseCase = SignOutUseCase(profileRepository)

    @Provides
    fun provideUpdateUserProfileUseCase(
        profileRepository: ProfileRepository
    ): UpdateUserProfileUseCase = UpdateUserProfileUseCase(profileRepository)

    @Provides
    fun provideUploadProfileImageUseCase(
        profileRepository: ProfileRepository
    ): UploadProfileImageUseCase = UploadProfileImageUseCase(profileRepository)
}
