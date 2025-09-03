package com.ghostdev.recall.domain.repositories

import com.ghostdev.recall.domain.models.Domain_User
import io.github.jan.supabase.auth.providers.builtin.SSO

interface AuthRepository {

    suspend fun signInWithEmail(email: String, password: String): SSO.Result<Domain_User>
    suspend fun signUpWithEmail(email: String, password: String): Result<Domain_User>

}