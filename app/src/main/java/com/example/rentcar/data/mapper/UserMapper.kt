package com.example.rentcar.data.mapper

import com.example.rentcar.data.local.entity.UserEntity
import com.example.rentcar.data.remote.dto.UserDto
import com.example.rentcar.domain.model.User
import com.example.rentcar.domain.model.UserRole

fun UserDto.toUser(): User {
    return User(
        id = id,
        email = email,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        role = UserRole.valueOf(role),
        profileImageUrl = profileImageUrl,
        createdAt = createdAt
    )
}

fun UserDto.toUserEntity(): UserEntity {
    return UserEntity(
        id = id,
        email = email,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        role = role,
        profileImageUrl = profileImageUrl,
        createdAt = createdAt
    )
}

fun UserEntity.toUser(): User {
    return User(
        id = id,
        email = email,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        role = UserRole.valueOf(role),
        profileImageUrl = profileImageUrl,
        createdAt = createdAt
    )
}

fun User.toUserEntity(): UserEntity {
    return UserEntity(
        id = id,
        email = email,
        firstName = firstName,
        lastName = lastName,
        phone = phone,
        role = role.name,
        profileImageUrl = profileImageUrl,
        createdAt = createdAt
    )
}

