package com.example.rentcar.data.remote.api

import com.example.rentcar.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.*

interface BookingApi {
    @GET("bookings")
    suspend fun getUserBookings(
        @Query("userId") userId: String? = null,
        @Query("status") status: String? = null
    ): Response<BookingListResponse>

    @GET("bookings/{id}")
    suspend fun getBookingById(@Path("id") bookingId: String): Response<BookingDto>

    @POST("bookings")
    suspend fun createBooking(@Body request: CreateBookingRequest): Response<BookingDto>

    @PUT("bookings/{id}/cancel")
    suspend fun cancelBooking(@Path("id") bookingId: String): Response<BookingDto>

    @PUT("bookings/{id}/confirm")
    suspend fun confirmBooking(@Path("id") bookingId: String): Response<BookingDto>

    @PUT("bookings/{id}/complete")
    suspend fun completeBooking(@Path("id") bookingId: String): Response<BookingDto>

    @PUT("bookings/{id}/extend")
    suspend fun extendBooking(
        @Path("id") bookingId: String,
        @Query("newEndDate") newEndDate: String
    ): Response<BookingDto>
}

