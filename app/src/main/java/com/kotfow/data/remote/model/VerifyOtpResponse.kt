package com.kotfow.data.remote.model

data class VerifyOtpResponse(
    val token: String,
    val profile: RemoteProfile,
)

data class RemoteProfile(
    val id: String,
    val name: String,
    val email: String,
    val avatarUrl: String,
)
