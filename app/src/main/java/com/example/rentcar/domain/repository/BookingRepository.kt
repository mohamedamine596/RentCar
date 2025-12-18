package com.example.rentcar.domain.repository

import com.example.rentcar.core.util.Resource
import com.example.rentcar.domain.model.Booking
import kotlinx.coroutines.flow.Flow

interface BookingRepository {
    suspend fun createBooking(
        vehicleId: String,
        startDate: String,
        endDate: String,
        pickupLocation: String,
        dropoffLocation: String,
        hasInsurance: Boolean
    ): Flow<Resource<Booking>>

    suspend fun getUserBookings(): Flow<Resource<List<Booking>>>
    suspend fun getAllBookings(): Flow<Resource<List<Booking>>> // Pour les admins
    suspend fun getBookingById(bookingId: String): Flow<Resource<Booking>>
    suspend fun cancelBooking(bookingId: String): Flow<Resource<Booking>>
    suspend fun extendBooking(bookingId: String, newEndDate: String): Flow<Resource<Booking>>
}

