package com.kotfow.data.repository

import com.kotfow.data.local.SessionDataStore
import com.kotfow.data.remote.api.KotFowApi
import com.kotfow.data.remote.model.LoginRequest
import com.kotfow.data.remote.model.VerifyOtpRequest
import com.kotfow.domain.model.AuthResult
import com.kotfow.domain.model.OtpSession
import com.kotfow.domain.model.Profile
import com.kotfow.domain.repository.AuthRepository
import com.kotfow.utils.retryNetwork
import javax.inject.Inject
import kotlinx.coroutines.flow.first

class AuthRepositoryImpl @Inject constructor(
    private val api: KotFowApi,
    private val sessionDataStore: SessionDataStore,
) : AuthRepository {
    override suspend fun requestOtp(identifier: String): OtpSession {
        val response = retryNetwork { api.login(LoginRequest(identifier = identifier)) }
        return OtpSession(sessionId = response.otpSessionId)
    }

    override suspend fun verifyOtp(sessionId: String, otp: String): AuthResult {
        val response = retryNetwork { api.verifyOtp(VerifyOtpRequest(otpSessionId = sessionId, otp = otp)) }
        val profile = Profile(
            id = response.profile.id,
            name = response.profile.name,
            email = response.profile.email,
            avatarUrl = response.profile.avatarUrl,
        )

        sessionDataStore.saveToken(response.token)
        sessionDataStore.saveProfile(profile)

        return AuthResult(
            token = response.token,
            profile = profile,
        )
    }

    override suspend fun getToken(): String? {
        return sessionDataStore.tokenFlow.first()
    }

    override suspend fun logout() {
        sessionDataStore.clear()
    }
}
