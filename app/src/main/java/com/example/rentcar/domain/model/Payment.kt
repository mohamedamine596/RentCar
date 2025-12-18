package com.example.rentcar.domain.model

data class Payment(
    val id: String,
    val bookingId: String,
    val amount: Double,
    val paymentMethod: PaymentMethod,
    val status: PaymentStatus,
    val transactionId: String?,
    val createdAt: String
)

enum class PaymentMethod {
    CREDIT_CARD,
    DEBIT_CARD,
    PAYPAL,
    CASH
}

data class PaymentCard(
    val id: String,
    val cardNumber: String,
    val cardHolderName: String,
    val expiryDate: String,
    val cvv: String,
    val isDefault: Boolean = false
)

