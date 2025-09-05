package com.ghostdev.recall.domain.repositories

import com.ghostdev.recall.domain.core.DataError
import com.ghostdev.recall.domain.core.Result
import com.ghostdev.recall.domain.models.User

interface AuthRepository {

    suspend fun signInWithEmail(email: String, password: String): Result<User, DataError.Supabase>
    suspend fun signUpWithEmail(email: String, password: String): Result<User, DataError.Supabase>
    suspend fun signInWithGoogle(idToken: String): Result<User, DataError.Supabase>
    suspend fun insertUserIntoTable(authUserId: String, email: String)
    suspend fun getCurrentUser(): User
    suspend fun updateUserName(name: String): Result<Unit, DataError.Supabase>
    fun isUserAuthenticated(): Boolean
    suspend fun signOut()
}