package com.kotfow.utils

import java.io.IOException
import kotlinx.coroutines.delay

// Retries only for network-like failures (IOException). HTTP failures are surfaced to UI immediately.
suspend fun <T> retryNetwork(
    attempts: Int = 2,
    initialDelayMs: Long = 300,
    factor: Double = 2.0,
    block: suspend () -> T,
): T {
    var currentDelay = initialDelayMs
    var lastError: IOException? = null

    repeat(attempts + 1) { attempt ->
        try {
            return block()
        } catch (e: IOException) {
            lastError = e
            if (attempt == attempts) throw e
            delay(currentDelay)
            currentDelay = (currentDelay * factor).toLong()
        }
    }

    throw lastError ?: IllegalStateException("Retry failed without IOException")
}
