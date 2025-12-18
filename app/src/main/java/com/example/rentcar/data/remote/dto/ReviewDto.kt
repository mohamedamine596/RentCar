package com.example.rentcar.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ReviewDto(
    @Json(name = "id") val id: String,
    @Json(name = "userId") val userId: String,
    @Json(name = "userName") val userName: String,
    @Json(name = "userImageUrl") val userImageUrl: String?,
    @Json(name = "vehicleId") val vehicleId: String,
    @Json(name = "bookingId") val bookingId: String,
    @Json(name = "rating") val rating: Float,
    @Json(name = "comment") val comment: String,
    @Json(name = "createdAt") val createdAt: String,
    @Json(name = "helpful") val helpful: Int = 0
)

@JsonClass(generateAdapter = true)
data class CreateReviewRequest(
    @Json(name = "vehicleId") val vehicleId: String,
    @Json(name = "bookingId") val bookingId: String,
    @Json(name = "rating") val rating: Float,
    @Json(name = "comment") val comment: String
)

@JsonClass(generateAdapter = true)
data class ReviewListResponse(
    @Json(name = "reviews") val reviews: List<ReviewDto>,
    @Json(name = "averageRating") val averageRating: Double,
    @Json(name = "totalReviews") val totalReviews: Int
)

