package com.example.rentcar.di

import com.example.rentcar.data.repository.AuthRepositoryImpl
import com.example.rentcar.data.repository.BookingRepositoryImpl
import com.example.rentcar.data.repository.VehicleRepositoryImpl
import com.example.rentcar.domain.repository.AuthRepository
import com.example.rentcar.domain.repository.BookingRepository
import com.example.rentcar.domain.repository.VehicleRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindVehicleRepository(
        vehicleRepositoryImpl: VehicleRepositoryImpl
    ): VehicleRepository

    @Binds
    @Singleton
    abstract fun bindBookingRepository(
        bookingRepositoryImpl: BookingRepositoryImpl
    ): BookingRepository
}

