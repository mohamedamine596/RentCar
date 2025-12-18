package com.example.rentcar.domain.repository

import com.example.rentcar.core.util.Resource
import com.example.rentcar.domain.model.Vehicle
import kotlinx.coroutines.flow.Flow

interface VehicleRepository {
    suspend fun getAllVehicles(
        category: String? = null,
        minPrice: Double? = null,
        maxPrice: Double? = null
    ): Flow<Resource<List<Vehicle>>>

    suspend fun getVehicleById(vehicleId: String): Flow<Resource<Vehicle>>
    suspend fun getFeaturedVehicles(): Flow<Resource<List<Vehicle>>>
    suspend fun getRecommendedVehicles(): Flow<Resource<List<Vehicle>>>
    suspend fun searchVehicles(query: String): Flow<Resource<List<Vehicle>>>

    // CRUD Operations for Admin
    suspend fun addVehicle(vehicle: Vehicle): Flow<Resource<Vehicle>>
    suspend fun updateVehicle(vehicle: Vehicle): Flow<Resource<Vehicle>>
    suspend fun deleteVehicle(vehicleId: String): Flow<Resource<Unit>>
}

