package com.example.aiassistant.data.datasource.profile

import android.net.Uri
import com.example.aiassistant.data.mapper.toDomainUser
import com.example.aiassistant.domain.models.User
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseProfileDataSource @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : ProfileDataSource {

    companion object {
        private const val USERS_COLLECTION = "users"
    }

    override suspend fun getCurrentUser(): User? {
        val firebaseUser = firebaseAuth.currentUser ?: return null
        val baseUser = firebaseUser.toDomainUser()

        return try {
            val userDoc = firestore.collection(USERS_COLLECTION)
                .document(firebaseUser.uid)
                .get()
                .await()

            if (userDoc.exists()) {
                baseUser.copy(
                    name = userDoc.getString("name") ?: baseUser.name,
                    profilePicture = userDoc.getString("profilePicture") ?: baseUser.profilePicture,
                    phoneNumber = userDoc.getString("phoneNumber") ?: baseUser.phoneNumber
                )
            } else {
                baseUser
            }
        } catch (e: Exception) {
            baseUser
        }
    }

    override suspend fun updateUserProfile(user: User): Result<Unit> {
        val firebaseUser = firebaseAuth.currentUser
            ?: return Result.failure(Exception("Пользователь не авторизован"))

        return try {
            val profileUpdates = UserProfileChangeRequest.Builder()
                .setDisplayName(user.name)
                .setPhotoUri(user.profilePicture?.let { Uri.parse(it) })
                .build()

            firebaseUser.updateProfile(profileUpdates).await()

            val userData = hashMapOf(
                "name" to user.name,
                "profilePicture" to user.profilePicture,
                "phoneNumber" to user.phoneNumber,
                "email" to user.email,
                "updatedAt" to Timestamp.now()
            )

            firestore.collection(USERS_COLLECTION)
                .document(firebaseUser.uid)
                .set(userData)
                .await()

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(Exception("Ошибка обновления профиля: ${e.message}"))
        }
    }

    override suspend fun signOut(): Result<Unit> {
        return try {
            firebaseAuth.signOut()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(Exception("Ошибка выхода: ${e.message}"))
        }
    }
}