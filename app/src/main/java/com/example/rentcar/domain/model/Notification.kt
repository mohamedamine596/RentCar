package com.example.rentcar.domain.model

data class Notification(
    val id: String,
    val userId: String,
    val title: String,
    val message: String,
    val type: NotificationType,
    val isRead: Boolean = false,
    val createdAt: String,
    val actionUrl: String? = null
)

enum class NotificationType {
    BOOKING_CONFIRMED,
    BOOKING_REMINDER,
    PAYMENT_SUCCESS,
    RETURN_REMINDER,
    PROMOTION,
    SYSTEM
}

