package com.example.rentcar.domain.model

import java.time.LocalDate

data class Booking(
    val id: String,
    val userId: String,
    val vehicleId: String,
    val vehicle: Vehicle? = null,
    val userName: String? = null, // Nom complet de l'utilisateur pour l'affichage
    val vehicleName: String? = null, // Nom du véhicule pour l'affichage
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
    val status: BookingStatus,
    val paymentStatus: PaymentStatus,
    val hasInsurance: Boolean,
    val createdAt: String,
    val updatedAt: String
)

enum class BookingStatus {
    PENDING,
    CONFIRMED,
    ACTIVE,
    COMPLETED,
    CANCELLED
}

enum class PaymentStatus {
    PENDING,
    SUCCESS,
    FAILED
}

