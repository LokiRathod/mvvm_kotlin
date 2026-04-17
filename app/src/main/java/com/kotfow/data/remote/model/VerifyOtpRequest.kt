package com.kotfow.data.remote.model

data class VerifyOtpRequest(
    val otpSessionId: String,
    val otp: String,
)
