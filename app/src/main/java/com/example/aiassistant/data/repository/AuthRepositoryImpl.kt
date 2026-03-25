package com.example.aiassistant.data.repository

import android.content.Context
import com.example.aiassistant.data.datasource.FirebaseAuthDataSource
import com.example.aiassistant.domain.models.User
import com.example.aiassistant.domain.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    private val dataSource: FirebaseAuthDataSource
): AuthRepository {

    override suspend fun signInWithEmailAndPassword(email: String, password: String): Result<User> =
        dataSource.signInWithEmailAndPassword(email, password)

    override suspend fun signInWithGoogle(context: Context): Result<User> =
        dataSource.signInWithGoogle(context)

    override suspend fun signUpWithEmailAndPassword(email: String, password: String): Result<User> =
        dataSource.signUpWithEmailAndPassword(email, password)

    override suspend fun signOut(): Result<Unit> = dataSource.signOut()

    override fun isUserAuthenticated(): Boolean = firebaseAuth.currentUser != null

}