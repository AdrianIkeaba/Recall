package com.ghostdev.recall.logging

import io.github.aakira.napier.Antilog
import io.github.aakira.napier.LogLevel
import io.github.aakira.napier.Napier
import platform.Foundation.NSLog

fun initLogging() {
    Napier.base(object : Antilog() {
        override fun performLog(
            priority: LogLevel,
            tag: String?,
            throwable: Throwable?,
            message: String?
        ) {
            NSLog("%s: %s", tag ?: "RecallApp", message ?: "")
        }
    })
}