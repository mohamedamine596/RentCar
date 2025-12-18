package com.example.rentcar.domain.model

data class User(
    val id: String,
    val email: String,
    val firstName: String,
    val lastName: String,
    val phone: String,
    val role: UserRole,
    val profileImageUrl: String? = null,
    val createdAt: String
)

enum class UserRole {
    CUSTOMER,
    STAFF,
    ADMIN
}

