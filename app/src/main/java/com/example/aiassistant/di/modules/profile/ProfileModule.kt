package com.example.aiassistant.di.modules.profile

import com.example.aiassistant.data.datasource.profile.FirebaseProfileDataSource
import com.example.aiassistant.data.datasource.profile.ProfileDataSource
import com.example.aiassistant.data.repository.ProfileRepositoryImpl
import com.example.aiassistant.domain.repository.ProfileRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object ProfileModule {

    @Provides
    @Singleton
    fun provideProfileDataSource(
        firebaseAuth: FirebaseAuth,
        firestore: FirebaseFirestore,
    ): ProfileDataSource = FirebaseProfileDataSource(firebaseAuth, firestore)

    @Provides
    @Singleton
    fun provideProfileRepository(
        profileDataSource: ProfileDataSource
    ): ProfileRepository = ProfileRepositoryImpl(profileDataSource)
}
