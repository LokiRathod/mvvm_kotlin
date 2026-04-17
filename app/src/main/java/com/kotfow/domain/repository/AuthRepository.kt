package com.kotfow.domain.repository

import com.kotfow.domain.model.AuthResult
import com.kotfow.domain.model.OtpSession

interface AuthRepository {
    suspend fun requestOtp(identifier: String): OtpSession
    suspend fun verifyOtp(sessionId: String, otp: String): AuthResult
    suspend fun getToken(): String?
    suspend fun logout()
}
