package com.example.rentcar.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class BookingDto(
    @Json(name = "id") val id: String,
    @Json(name = "userId") val userId: String,
    @Json(name = "vehicleId") val vehicleId: String,
    @Json(name = "vehicle") val vehicle: VehicleDto? = null,
    @Json(name = "startDate") val startDate: String,
    @Json(name = "endDate") val endDate: String,
    @Json(name = "pickupLocation") val pickupLocation: String,
    @Json(name = "dropoffLocation") val dropoffLocation: String,
    @Json(name = "totalDays") val totalDays: Int,
    @Json(name = "pricePerDay") val pricePerDay: Double,
    @Json(name = "subtotal") val subtotal: Double,
    @Json(name = "insuranceCost") val insuranceCost: Double,
    @Json(name = "tax") val tax: Double,
    @Json(name = "totalPrice") val totalPrice: Double,
    @Json(name = "status") val status: String,
    @Json(name = "paymentStatus") val paymentStatus: String,
    @Json(name = "hasInsurance") val hasInsurance: Boolean,
    @Json(name = "createdAt") val createdAt: String,
    @Json(name = "updatedAt") val updatedAt: String
)

@JsonClass(generateAdapter = true)
data class CreateBookingRequest(
    @Json(name = "vehicleId") val vehicleId: String,
    @Json(name = "startDate") val startDate: String,
    @Json(name = "endDate") val endDate: String,
    @Json(name = "pickupLocation") val pickupLocation: String,
    @Json(name = "dropoffLocation") val dropoffLocation: String,
    @Json(name = "hasInsurance") val hasInsurance: Boolean
)

@JsonClass(generateAdapter = true)
data class BookingListResponse(
    @Json(name = "bookings") val bookings: List<BookingDto>,
    @Json(name = "total") val total: Int
)

