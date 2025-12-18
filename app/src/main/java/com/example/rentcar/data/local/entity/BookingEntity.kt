package com.example.rentcar.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookings")
data class BookingEntity(
    @PrimaryKey
    val id: String,
    val userId: String,
    val vehicleId: String,
    val startDate: String,
    val endDate: String,
    val pickupLocation: String,
    val dropoffLocation: String,
    val totalDays: Int,
    val pricePerDay: Double,
    val subtotal: Double,
    val insuranceCost: Double,
    val tax: Double,
    val totalPrice: Double,
    val status: String,
    val paymentStatus: String,
    val hasInsurance: Boolean,
    val createdAt: String,
    val updatedAt: String
)

