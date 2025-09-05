package com.ghostdev.recall.domain.core

sealed interface DataError: Error {

    data class Supabase(
        val message: String
    ) : DataError

    enum class Remote: DataError {
        REQUEST_TIMEOUT,
        TOO_MANY_REQUESTS,
        NO_INTERNET,
        SERVER,
        SERIALIZATION,
        UNKNOWN
    }

    enum class Local: DataError {
        DISK_FULL,
        UNKNOWN
    }
}