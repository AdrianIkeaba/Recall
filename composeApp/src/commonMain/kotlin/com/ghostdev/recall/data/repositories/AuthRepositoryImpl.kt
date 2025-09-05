package com.ghostdev.recall.data.repositories

import com.ghostdev.recall.data.mappers.toUser
import com.ghostdev.recall.data.models.UserDto
import com.ghostdev.recall.domain.core.DataError
import com.ghostdev.recall.domain.core.Result
import com.ghostdev.recall.domain.models.User
import com.ghostdev.recall.domain.repositories.AuthRepository
import io.github.aakira.napier.Napier
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.Google
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.postgrest.from
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

//import io.github.jan.supabase.postgrest.eq

class AuthRepositoryImpl(
    private val client: SupabaseClient
): AuthRepository {

    override suspend fun signInWithEmail(
        email: String,
        password: String
    ): Result<User, DataError.Supabase> {
        return try {
            client.auth.signInWith(Email) {
                this.email = email
                this.password = password
            }
            val user = getCurrentUser()
            Napier.i("SignIn success: $user")
            Result.Success(user)
        } catch (e: Exception) {
            val error = DataError.Supabase(
                message = e.message ?: "Sign in failed"
            )
            Result.Error(error)
        }
    }

    override suspend fun signUpWithEmail(email: String, password: String): Result<User, DataError.Supabase> {
        return try {
            val authUser = client.auth.signUpWith(Email) {
                this.email = email
                this.password = password
            }
            // add user to table called users
            if(authUser != null) {
                insertUserIntoTable(authUser.id, email)
            }

            val user = getCurrentUser()
            Napier.i("SignUp success: $user")
            Result.Success(user)
        } catch (e: Exception) {
            val error = DataError.Supabase(
                message = e.message ?: "Sign up failed"
            )
            Result.Error(error)
        }
    }

    override suspend fun signInWithGoogle(idToken: String): Result<User, DataError.Supabase> {
        return try {
            client.auth.signInWith(Google) {
//                this.idToken = idToken
            }

            val user = getCurrentUser()
            Result.Success(user)
        } catch (e: Exception) {
            val error = DataError.Supabase(
                message = e.message ?: "Sign in with google failed"
            )
            Result.Error(error)
        }
    }

    @OptIn(ExperimentalTime::class)
    override suspend fun insertUserIntoTable(authUserId: String, email: String) {

        val userDto = UserDto(
            id = authUserId,
            email = email,
            name = null,
            profilePictureUrl = "avatar_1.png",
            subscriptionTier = "free",
            revenueCatUserId = null,
            freeMinutesUsed = 0,
            totalMinutesLimit = 600,
            localUploadsUsed = 0,
            localUploadsLimit = 500,
            createdAt = Clock.System.now().toLocalDateTime(TimeZone.UTC).toString(),
            updatedAt = Clock.System.now().toLocalDateTime(TimeZone.UTC).toString()
        )

        client
            .from("users")
            .insert(userDto)
    }
    override suspend fun getCurrentUser(): User {
        val authUser = client.auth.currentUserOrNull()
            ?: throw Exception("User not authenticated")

        val userDto = client
            .from("users")
            .select {
                filter {
                    eq("id", authUser.id)
                }
            }
            .decodeSingle<UserDto>()
        Napier.i("get Current User: $userDto")
        return userDto.toUser()
    }

    override fun isUserAuthenticated(): Boolean {
        return client.auth.currentSessionOrNull() != null
    }

    override suspend fun updateUserName(name: String): Result<Unit, DataError.Supabase> {
        return try {
            val userId = client.auth.currentUserOrNull()?.id ?: throw
            Exception("User not authenticated")
            client.from("users").update(
                mapOf("name" to name)
            ) {
                filter {
                    eq("id", userId)
                }
            }
            Napier.i("update User Name success")
            Result.Success(Unit)
        } catch (e: Exception) {
            val error = DataError.Supabase(
                message = e.message ?: "update user name failed"
            )
            Result.Error(error)
        }
    }

    override suspend fun signOut() {
        client.auth.signOut()
    }
}


