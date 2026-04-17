package com.kotfow.data.remote.model

data class LoginResponse(
    val otpSessionId: String,
    val message: String,
)
