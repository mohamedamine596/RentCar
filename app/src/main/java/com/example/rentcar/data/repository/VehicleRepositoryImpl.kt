package com.example.rentcar.data.repository

import com.example.rentcar.core.util.Resource
import com.example.rentcar.data.local.dao.VehicleDao
import com.example.rentcar.data.mapper.toVehicle
import com.example.rentcar.data.mapper.toVehicleEntity
import com.example.rentcar.data.remote.mock.MockDataService
import com.example.rentcar.domain.model.Vehicle
import com.example.rentcar.domain.repository.VehicleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class VehicleRepositoryImpl @Inject constructor(
    private val mockDataService: MockDataService,
    private val vehicleDao: VehicleDao
) : VehicleRepository {

    override suspend fun getAllVehicles(
        category: String?,
        minPrice: Double?,
        maxPrice: Double?
    ): Flow<Resource<List<Vehicle>>> = flow {
        try {
            emit(Resource.Loading())

            val vehicles = mockDataService.getAllVehicles(category, minPrice, maxPrice)
            val vehicleList = vehicles.map { it.toVehicle() }

            // Cache vehicles locally
            vehicleDao.insertVehicles(vehicles.map { it.toVehicleEntity() })

            emit(Resource.Success(vehicleList))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An error occurred while fetching vehicles"))

            // Fallback to cached data
            vehicleDao.getAllVehicles().collect { cachedVehicles ->
                if (cachedVehicles.isNotEmpty()) {
                    emit(Resource.Success(cachedVehicles.map { it.toVehicle() }))
                }
            }
        }
    }

    override suspend fun getVehicleById(vehicleId: String): Flow<Resource<Vehicle>> = flow {
        try {
            emit(Resource.Loading())

            val vehicle = mockDataService.getVehicleById(vehicleId)

            if (vehicle != null) {
                val vehicleModel = vehicle.toVehicle()
                vehicleDao.insertVehicle(vehicle.toVehicleEntity())
                emit(Resource.Success(vehicleModel))
            } else {
                emit(Resource.Error("Vehicle not found"))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An error occurred"))

            // Fallback to cached data
            vehicleDao.getVehicleById(vehicleId).collect { cachedVehicle ->
                cachedVehicle?.let {
                    emit(Resource.Success(it.toVehicle()))
                }
            }
        }
    }

    override suspend fun getFeaturedVehicles(): Flow<Resource<List<Vehicle>>> = flow {
        try {
            emit(Resource.Loading())

            val vehicles = mockDataService.getFeaturedVehicles()
            val vehicleList = vehicles.map { it.toVehicle() }

            emit(Resource.Success(vehicleList))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An error occurred"))
        }
    }

    override suspend fun getRecommendedVehicles(): Flow<Resource<List<Vehicle>>> = flow {
        try {
            emit(Resource.Loading())

            val vehicles = mockDataService.getRecommendedVehicles()
            val vehicleList = vehicles.map { it.toVehicle() }

            emit(Resource.Success(vehicleList))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An error occurred"))
        }
    }

    override suspend fun searchVehicles(query: String): Flow<Resource<List<Vehicle>>> = flow {
        try {
            emit(Resource.Loading())

            val allVehicles = mockDataService.getAllVehicles()
            val filteredVehicles = allVehicles.filter {
                it.name.contains(query, ignoreCase = true) ||
                it.brand.contains(query, ignoreCase = true) ||
                it.model.contains(query, ignoreCase = true) ||
                it.category.contains(query, ignoreCase = true)
            }

            emit(Resource.Success(filteredVehicles.map { it.toVehicle() }))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An error occurred during search"))
        }
    }

    override suspend fun addVehicle(vehicle: Vehicle): Flow<Resource<Vehicle>> = flow {
        try {
            emit(Resource.Loading())

            val vehicleDto = vehicle.toVehicleEntity()
            mockDataService.addVehicle(vehicleDto)
            vehicleDao.insertVehicle(vehicleDto)

            emit(Resource.Success(vehicle))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Échec de l'ajout du véhicule"))
        }
    }

    override suspend fun updateVehicle(vehicle: Vehicle): Flow<Resource<Vehicle>> = flow {
        try {
            emit(Resource.Loading())

            val vehicleDto = vehicle.toVehicleEntity()
            mockDataService.updateVehicle(vehicleDto)
            vehicleDao.updateVehicle(vehicleDto)

            emit(Resource.Success(vehicle))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Échec de la mise à jour du véhicule"))
        }
    }

    override suspend fun deleteVehicle(vehicleId: String): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())

            mockDataService.deleteVehicle(vehicleId)
            vehicleDao.deleteVehicleById(vehicleId)

            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Échec de la suppression du véhicule"))
        }
    }
}

