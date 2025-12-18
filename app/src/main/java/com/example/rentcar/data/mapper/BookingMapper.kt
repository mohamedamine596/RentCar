package com.example.rentcar.data.mapper

import com.example.rentcar.data.local.entity.BookingEntity
import com.example.rentcar.data.remote.dto.BookingDto
import com.example.rentcar.domain.model.Booking
import com.example.rentcar.domain.model.BookingStatus
import com.example.rentcar.domain.model.PaymentStatus

fun BookingDto.toBooking(): Booking {
    return Booking(
        id = id,
        userId = userId,
        vehicleId = vehicleId,
        vehicle = vehicle?.toVehicle(),
        startDate = startDate,
        endDate = endDate,
        pickupLocation = pickupLocation,
        dropoffLocation = dropoffLocation,
        totalDays = totalDays,
        pricePerDay = pricePerDay,
        subtotal = subtotal,
        insuranceCost = insuranceCost,
        tax = tax,
        totalPrice = totalPrice,
        status = BookingStatus.valueOf(status),
        paymentStatus = PaymentStatus.valueOf(paymentStatus),
        hasInsurance = hasInsurance,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun BookingDto.toBookingEntity(): BookingEntity {
    return BookingEntity(
        id = id,
        userId = userId,
        vehicleId = vehicleId,
        startDate = startDate,
        endDate = endDate,
        pickupLocation = pickupLocation,
        dropoffLocation = dropoffLocation,
        totalDays = totalDays,
        pricePerDay = pricePerDay,
        subtotal = subtotal,
        insuranceCost = insuranceCost,
        tax = tax,
        totalPrice = totalPrice,
        status = status,
        paymentStatus = paymentStatus,
        hasInsurance = hasInsurance,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun BookingEntity.toBooking(): Booking {
    return Booking(
        id = id,
        userId = userId,
        vehicleId = vehicleId,
        vehicle = null,
        startDate = startDate,
        endDate = endDate,
        pickupLocation = pickupLocation,
        dropoffLocation = dropoffLocation,
        totalDays = totalDays,
        pricePerDay = pricePerDay,
        subtotal = subtotal,
        insuranceCost = insuranceCost,
        tax = tax,
        totalPrice = totalPrice,
        status = BookingStatus.valueOf(status),
        paymentStatus = PaymentStatus.valueOf(paymentStatus),
        hasInsurance = hasInsurance,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

