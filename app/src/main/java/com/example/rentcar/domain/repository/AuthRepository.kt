package com.example.rentcar.domain.repository

import com.example.rentcar.core.util.Resource
import com.example.rentcar.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(email: String, password: String): Flow<Resource<User>>
    suspend fun register(
        email: String,
        password: String,
        firstName: String,
        lastName: String,
        phone: String
    ): Flow<Resource<User>>
    suspend fun forgotPassword(email: String): Flow<Resource<String>>
    suspend fun logout(): Flow<Resource<Unit>>
    fun getCurrentUser(): Flow<User?>
    fun isLoggedIn(): Flow<Boolean>
}

