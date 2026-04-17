package com.kotfow.domain.model

data class AuthResult(
    val token: String,
    val profile: Profile,
)
