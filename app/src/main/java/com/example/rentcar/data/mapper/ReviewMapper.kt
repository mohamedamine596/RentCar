package com.example.rentcar.data.mapper

import com.example.rentcar.data.remote.dto.ReviewDto
import com.example.rentcar.domain.model.Review

fun ReviewDto.toReview(): Review {
    return Review(
        id = id,
        userId = userId,
        userName = userName,
        userImageUrl = userImageUrl,
        vehicleId = vehicleId,
        bookingId = bookingId,
        rating = rating,
        comment = comment,
        createdAt = createdAt,
        helpful = helpful
    )
}

