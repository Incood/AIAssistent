package com.example.aiassistant.data.datasource

import android.content.Context
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import com.example.aiassistant.R
import com.example.aiassistant.data.mapper.toDomainUser
import com.example.aiassistant.domain.models.User
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.GoogleAuthProvider
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseAuthDataSource @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    @ApplicationContext private val context: Context
) {

    private val credentialManager = CredentialManager.create(context)

    fun isUserLoggedIn(): Boolean = firebaseAuth.currentUser != null

    suspend fun signInWithEmailAndPassword(email: String, password: String): Result<User> {
        return try {
            val result = firebaseAuth.signInWithEmailAndPassword(email, password).await()
            val user = result.user?.toDomainUser()
            if (user != null) Result.success(user) else Result.failure(Exception("Пользователь не найден"))
        } catch (e: Exception) {
            Result.failure(handleFirebaseError(e))
        }
    }

    suspend fun signInWithGoogle(activityContext: Context): Result<User> {
        return try {
            val googleIdOption = GetGoogleIdOption.Builder()
                .setFilterByAuthorizedAccounts(false)
                .setServerClientId(context.getString(R.string.default_web_client_id))
                .setAutoSelectEnabled(true)
                .build()

            val request = GetCredentialRequest.Builder()
                .addCredentialOption(googleIdOption)
                .build()

            val result = credentialManager.getCredential(
                context = activityContext,
                request = request
            )

            val credential = result.credential
            if (credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                try {
                    val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
                    val firebaseCredential = GoogleAuthProvider.getCredential(googleIdTokenCredential.idToken, null)
                    val authResult = firebaseAuth.signInWithCredential(firebaseCredential).await()

                    authResult.user?.toDomainUser()?.let {
                        Result.success(it)
                    } ?: Result.failure(Exception("Ошибка профиля Google"))
                } catch (e: GoogleIdTokenParsingException) {
                    Result.failure(Exception("Ошибка парсинга токена: ${e.message}"))
                }
            } else {
                Result.failure(Exception("Тип учетных данных не поддерживается: ${credential.type}"))
            }
        } catch (e: Exception) {
            Result.failure(handleFirebaseError(e))
        }
    }

    suspend fun signUpWithEmailAndPassword(email: String, password: String): Result<User> {
        return try {
            val result = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
            result.user?.toDomainUser()?.let {
                Result.success(it)
            } ?: Result.failure(Exception("Ошибка регистрации"))
        } catch (e: Exception) {
            Result.failure(handleFirebaseError(e))
        }
    }

    suspend fun signOut(): Result<Unit> = try {
        firebaseAuth.signOut()
        credentialManager.clearCredentialState(ClearCredentialStateRequest())
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

    private fun handleFirebaseError(exception: Exception): Exception {
        return when (exception) {
            is androidx.credentials.exceptions.GetCredentialCancellationException ->
                Exception("Вход отменен")
            is FirebaseAuthInvalidCredentialsException -> Exception("Неверные данные")
            is FirebaseAuthInvalidUserException -> Exception("Пользователь не существует")
            is FirebaseAuthUserCollisionException -> Exception("Email уже используется")
            is FirebaseNetworkException -> Exception("Проблема с интернетом")
            else -> Exception(exception.localizedMessage ?: "Ошибка")
        }
    }
}