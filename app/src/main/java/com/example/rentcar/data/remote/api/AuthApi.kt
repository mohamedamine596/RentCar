package com.example.rentcar.data.remote.api

import com.example.rentcar.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.*

interface AuthApi {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>

    @POST("auth/forgot-password")
    suspend fun forgotPassword(@Body request: ForgotPasswordRequest): Response<MessageResponse>

    @GET("auth/me")
    suspend fun getCurrentUser(): Response<UserDto>

    @PUT("auth/profile")
    suspend fun updateProfile(@Body user: UserDto): Response<UserDto>
}

