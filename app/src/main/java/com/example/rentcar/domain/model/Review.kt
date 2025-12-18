package com.example.rentcar.domain.model

data class Review(
    val id: String,
    val userId: String,
    val userName: String,
    val userImageUrl: String?,
    val vehicleId: String,
    val bookingId: String,
    val rating: Float,
    val comment: String,
    val createdAt: String,
    val helpful: Int = 0
)

data class ReviewStats(
    val averageRating: Double,
    val totalReviews: Int,
    val fiveStars: Int,
    val fourStars: Int,
    val threeStars: Int,
    val twoStars: Int,
    val oneStars: Int
)

