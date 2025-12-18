package com.example.rentcar.data.remote.api

import com.example.rentcar.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.*

interface VehicleApi {
    @GET("vehicles")
    suspend fun getAllVehicles(
        @Query("category") category: String? = null,
        @Query("minPrice") minPrice: Double? = null,
        @Query("maxPrice") maxPrice: Double? = null,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ): Response<VehicleListResponse>

    @GET("vehicles/{id}")
    suspend fun getVehicleById(@Path("id") vehicleId: String): Response<VehicleDto>

    @GET("vehicles/featured")
    suspend fun getFeaturedVehicles(): Response<VehicleListResponse>

    @GET("vehicles/recommended")
    suspend fun getRecommendedVehicles(): Response<VehicleListResponse>

    @POST("vehicles")
    suspend fun createVehicle(@Body request: CreateVehicleRequest): Response<VehicleDto>

    @PUT("vehicles/{id}")
    suspend fun updateVehicle(
        @Path("id") vehicleId: String,
        @Body request: CreateVehicleRequest
    ): Response<VehicleDto>

    @DELETE("vehicles/{id}")
    suspend fun deleteVehicle(@Path("id") vehicleId: String): Response<MessageResponse>

    @GET("vehicles/{id}/availability")
    suspend fun checkAvailability(
        @Path("id") vehicleId: String,
        @Query("startDate") startDate: String,
        @Query("endDate") endDate: String
    ): Response<MessageResponse>
}

