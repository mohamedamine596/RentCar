package com.example.rentcar.domain.model

data class Vehicle(
    val id: String,
    val name: String,
    val brand: String,
    val model: String,
    val year: Int,
    val category: String,
    val pricePerDay: Double,
    val imageUrl: String,
    val images: List<String> = listOf(imageUrl),
    val description: String,
    val seats: Int,
    val transmission: String,
    val fuelType: String,
    val mileage: Double,
    val features: List<String>,
    val rating: Double,
    val reviewCount: Int,
    val status: VehicleStatus,
    val location: String,
    val licensePlate: String
)

enum class VehicleStatus {
    AVAILABLE,
    RENTED,
    MAINTENANCE
}

data class VehicleCategory(
    val id: String,
    val name: String,
    val iconName: String
)

