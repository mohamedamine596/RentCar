package com.example.rentcar.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.rentcar.data.local.converter.Converters

@Entity(tableName = "vehicles")
@TypeConverters(Converters::class)
data class VehicleEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val brand: String,
    val model: String,
    val year: Int,
    val category: String,
    val pricePerDay: Double,
    val imageUrl: String,
    val images: List<String>,
    val description: String,
    val seats: Int,
    val transmission: String,
    val fuelType: String,
    val mileage: Double,
    val features: List<String>,
    val rating: Double,
    val reviewCount: Int,
    val status: String,
    val location: String,
    val licensePlate: String,
    val cachedAt: Long = System.currentTimeMillis()
)

