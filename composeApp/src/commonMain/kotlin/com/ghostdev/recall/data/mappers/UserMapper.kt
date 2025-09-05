package com.ghostdev.recall.data.mappers

import com.ghostdev.recall.data.models.UserDto
import com.ghostdev.recall.domain.models.User

fun UserDto.toUser(): User {
    return User(
        id = id,
        email = email,
        name = name,
        profilePictureUrl = profilePictureUrl,
        subscriptionTier = subscriptionTier,
        revenueCatUserId = revenueCatUserId,
        freeMinutesUsed = freeMinutesUsed,
        totalMinutesLimit = totalMinutesLimit,
        localUploadsUsed = localUploadsUsed,
        localUploadsLimit = localUploadsLimit,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}