package com.example.aiassistant.data.mapper

import com.example.aiassistant.domain.models.User
import com.google.firebase.auth.FirebaseUser

fun FirebaseUser.toDomainUser(): User {
    return User(
        id = uid,
        email = email ?: "",
        name = displayName,
        profilePicture = photoUrl?.toString(),
        phoneNumber = phoneNumber
    )
}