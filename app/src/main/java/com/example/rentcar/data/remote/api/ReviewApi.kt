package com.example.rentcar.data.remote.api

import com.example.rentcar.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.*

interface ReviewApi {
    @GET("reviews/vehicle/{vehicleId}")
    suspend fun getVehicleReviews(@Path("vehicleId") vehicleId: String): Response<ReviewListResponse>

    @GET("reviews/user")
    suspend fun getUserReviews(): Response<ReviewListResponse>

    @POST("reviews")
    suspend fun createReview(@Body request: CreateReviewRequest): Response<ReviewDto>

    @DELETE("reviews/{id}")
    suspend fun deleteReview(@Path("id") reviewId: String): Response<MessageResponse>
}

