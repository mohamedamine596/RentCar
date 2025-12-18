package com.example.rentcar.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val id: String,
    val email: String,
    val firstName: String,
    val lastName: String,
    val phone: String,
    val role: String,
    val profileImageUrl: String?,
    val createdAt: String,
    val password: String? = null // Pour vérifier les credentials localement
)

