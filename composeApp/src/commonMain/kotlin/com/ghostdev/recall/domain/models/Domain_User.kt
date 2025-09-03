package com.ghostdev.recall.domain.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


data class Domain_User(
    val id: String,
    val email: String,
    val name: String? = null,
    val profilePictureUrl: String = "avatar_1.png",
    val subscriptionTier: String = "free",
    val revenueCatUserId: String? = null,
    val freeMinutesUsed: Int = 0,
    val totalMinutesLimit: Int = 600,
    val localUploadsUsed: Int = 0,
    val localUploadsLimit: Int = 500,
    val createdAt: String,
    val updatedAt: String
)