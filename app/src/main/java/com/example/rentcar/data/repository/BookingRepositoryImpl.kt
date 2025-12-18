package com.example.rentcar.data.repository

import com.example.rentcar.core.util.Resource
import com.example.rentcar.data.local.dao.BookingDao
import com.example.rentcar.data.local.datastore.PreferencesManager
import com.example.rentcar.data.mapper.toBooking
import com.example.rentcar.data.mapper.toBookingEntity
import com.example.rentcar.data.remote.dto.CreateBookingRequest
import com.example.rentcar.data.remote.mock.MockDataService
import com.example.rentcar.domain.model.Booking
import com.example.rentcar.domain.repository.BookingRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BookingRepositoryImpl @Inject constructor(
    private val mockDataService: MockDataService,
    private val bookingDao: BookingDao,
    private val preferencesManager: PreferencesManager
) : BookingRepository {

    override suspend fun createBooking(
        vehicleId: String,
        startDate: String,
        endDate: String,
        pickupLocation: String,
        dropoffLocation: String,
        hasInsurance: Boolean
    ): Flow<Resource<Booking>> = flow {
        try {
            emit(Resource.Loading())

            val userId = preferencesManager.userId.first() ?: throw Exception("User not logged in")

            val request = CreateBookingRequest(
                vehicleId = vehicleId,
                startDate = startDate,
                endDate = endDate,
                pickupLocation = pickupLocation,
                dropoffLocation = dropoffLocation,
                hasInsurance = hasInsurance
            )

            val bookingDto = mockDataService.createBooking(request, userId)
            val booking = bookingDto.toBooking()

            // Cache booking locally
            bookingDao.insertBooking(bookingDto.toBookingEntity())

            emit(Resource.Success(booking))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An error occurred while creating booking"))
        }
    }

    override suspend fun getUserBookings(): Flow<Resource<List<Booking>>> = flow {
        try {
            emit(Resource.Loading())

            val userId = preferencesManager.userId.first() ?: throw Exception("User not logged in")

            val bookings = mockDataService.getUserBookings(userId)
            val bookingList = bookings.map { it.toBooking() }

            // Cache bookings locally
            bookingDao.insertBookings(bookings.map { it.toBookingEntity() })

            emit(Resource.Success(bookingList))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An error occurred"))

            // Fallback to cached data
            val userId = preferencesManager.userId.first()
            if (userId != null) {
                bookingDao.getBookingsByUserId(userId).collect { cachedBookings ->
                    if (cachedBookings.isNotEmpty()) {
                        emit(Resource.Success(cachedBookings.map { it.toBooking() }))
                    }
                }
            }
        }
    }

    override suspend fun getAllBookings(): Flow<Resource<List<Booking>>> = flow {
        try {
            emit(Resource.Loading())

            // Récupérer toutes les réservations depuis la base de données locale
            bookingDao.getAllBookings().collect { cachedBookings ->
                val bookingList = cachedBookings.map { it.toBooking() }
                emit(Resource.Success(bookingList))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An error occurred while fetching all bookings"))
        }
    }

    override suspend fun getBookingById(bookingId: String): Flow<Resource<Booking>> = flow {
        try {
            emit(Resource.Loading())

            bookingDao.getBookingById(bookingId).collect { cachedBooking ->
                cachedBooking?.let {
                    emit(Resource.Success(it.toBooking()))
                } ?: emit(Resource.Error("Booking not found"))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An error occurred"))
        }
    }

    override suspend fun cancelBooking(bookingId: String): Flow<Resource<Booking>> = flow {
        try {
            emit(Resource.Loading())

            kotlinx.coroutines.delay(1000) // Simulate API call

            // Update local cache
            bookingDao.getBookingById(bookingId).first()?.let { booking ->
                val updated = booking.copy(status = "CANCELLED")
                bookingDao.updateBooking(updated)
                emit(Resource.Success(updated.toBooking()))
            } ?: emit(Resource.Error("Booking not found"))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An error occurred"))
        }
    }

    override suspend fun extendBooking(bookingId: String, newEndDate: String): Flow<Resource<Booking>> = flow {
        try {
            emit(Resource.Loading())

            kotlinx.coroutines.delay(1000) // Simulate API call

            // Update local cache
            bookingDao.getBookingById(bookingId).first()?.let { booking ->
                val updated = booking.copy(endDate = newEndDate)
                bookingDao.updateBooking(updated)
                emit(Resource.Success(updated.toBooking()))
            } ?: emit(Resource.Error("Booking not found"))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An error occurred"))
        }
    }
}

