package com.kotfow.data.remote.api

import com.kotfow.data.remote.model.GetUsersResponse
import com.kotfow.data.remote.model.LoginRequest
import com.kotfow.data.remote.model.LoginResponse
import com.kotfow.data.remote.model.VerifyOtpRequest
import com.kotfow.data.remote.model.VerifyOtpResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface KotFowApi {
    @POST("login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @POST("verifyOtp")
    suspend fun verifyOtp(@Body request: VerifyOtpRequest): VerifyOtpResponse

    @GET("users")
    suspend fun getUsers(@Header("Authorization") bearerToken: String): GetUsersResponse
}
