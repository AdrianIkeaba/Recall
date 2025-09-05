package com.ghostdev.recall.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val id: String,
    val email: String,
    val name: String? = null,
    @SerialName("profile_picture_url")
    val profilePictureUrl: String = "avatar_1.png",
    @SerialName("subscription_tier")
    val subscriptionTier: String = "free",
    @SerialName("revenuecat_user_id")
    val revenueCatUserId: String? = null,
    @SerialName("free_minutes_used")
    val freeMinutesUsed: Int = 0,
    @SerialName("total_minutes_limit")
    val totalMinutesLimit: Int = 600,
    @SerialName("local_uploads_used")
    val localUploadsUsed: Int = 0,
    @SerialName("local_uploads_limit")
    val localUploadsLimit: Int = 500,
    @SerialName("created_at")
    val createdAt: String,
    @SerialName("updated_at")
    val updatedAt: String
)
