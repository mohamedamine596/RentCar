package com.example.rentcar.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class VehicleDto(
    @Json(name = "id") val id: String,
    @Json(name = "name") val name: String,
    @Json(name = "brand") val brand: String,
    @Json(name = "model") val model: String,
    @Json(name = "year") val year: Int,
    @Json(name = "category") val category: String,
    @Json(name = "pricePerDay") val pricePerDay: Double,
    @Json(name = "imageUrl") val imageUrl: String,
    @Json(name = "images") val images: List<String> = listOf(imageUrl),
    @Json(name = "description") val description: String,
    @Json(name = "seats") val seats: Int,
    @Json(name = "transmission") val transmission: String,
    @Json(name = "fuelType") val fuelType: String,
    @Json(name = "mileage") val mileage: Double,
    @Json(name = "features") val features: List<String>,
    @Json(name = "rating") val rating: Double,
    @Json(name = "reviewCount") val reviewCount: Int,
    @Json(name = "status") val status: String,
    @Json(name = "location") val location: String,
    @Json(name = "licensePlate") val licensePlate: String
)

@JsonClass(generateAdapter = true)
data class VehicleListResponse(
    @Json(name = "vehicles") val vehicles: List<VehicleDto>,
    @Json(name = "total") val total: Int
)

@JsonClass(generateAdapter = true)
data class CreateVehicleRequest(
    @Json(name = "name") val name: String,
    @Json(name = "brand") val brand: String,
    @Json(name = "model") val model: String,
    @Json(name = "year") val year: Int,
    @Json(name = "category") val category: String,
    @Json(name = "pricePerDay") val pricePerDay: Double,
    @Json(name = "imageUrl") val imageUrl: String,
    @Json(name = "description") val description: String,
    @Json(name = "seats") val seats: Int,
    @Json(name = "transmission") val transmission: String,
    @Json(name = "fuelType") val fuelType: String,
    @Json(name = "mileage") val mileage: Double,
    @Json(name = "features") val features: List<String>,
    @Json(name = "location") val location: String,
    @Json(name = "licensePlate") val licensePlate: String
)

