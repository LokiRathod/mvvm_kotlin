package com.kotfow.utils

import java.io.IOException

object ErrorMapper {
    fun toMessage(throwable: Throwable): Pair<String, Boolean> {
        return when (throwable) {
            is IOException -> "No internet connection. Please check your network and retry." to true
            else -> {
                val httpCode = throwable.httpCodeOrNull()
                if (httpCode != null) {
                    val code = httpCode
                when (code) {
                    400 -> "Invalid request. Please check your input and retry." to false
                    401 -> "Invalid OTP or session expired." to true
                    500 -> "Server error. Please retry." to true
                    else -> "Request failed ($code). Please retry." to true
                }
                } else {
                    "Something went wrong. Please retry." to true
                }
            }
        }
    }
}

private fun Throwable.httpCodeOrNull(): Int? {
    if (this.javaClass.name != "retrofit2.HttpException") return null
    return runCatching {
        val method = this.javaClass.getMethod("code")
        (method.invoke(this) as? Int)
    }.getOrNull()
}
