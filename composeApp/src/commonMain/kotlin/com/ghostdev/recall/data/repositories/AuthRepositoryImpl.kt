package com.ghostdev.recall.data.repositories

import com.ghostdev.recall.domain.repositories.AuthRepository

class AuthRepositoryImpl(): AuthRepository {
    override suspend fun signInWithEmail(
        email: String,
        password: String
    ): Result<User> {
        TODO("Not yet implemented")
    }

    override suspend fun signUpWithEmail(
        email: String,
        password: String
    ): Result<User> {
        TODO("Not yet implemented")
    }


}