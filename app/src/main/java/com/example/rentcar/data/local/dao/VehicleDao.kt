package com.example.rentcar.data.local.dao

import androidx.room.*
import com.example.rentcar.data.local.entity.VehicleEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VehicleDao {
    @Query("SELECT * FROM vehicles")
    fun getAllVehicles(): Flow<List<VehicleEntity>>

    @Query("SELECT * FROM vehicles WHERE id = :vehicleId")
    fun getVehicleById(vehicleId: String): Flow<VehicleEntity?>

    @Query("SELECT * FROM vehicles WHERE category = :category")
    fun getVehiclesByCategory(category: String): Flow<List<VehicleEntity>>

    @Query("SELECT * FROM vehicles WHERE status = :status")
    fun getVehiclesByStatus(status: String): Flow<List<VehicleEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVehicle(vehicle: VehicleEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVehicles(vehicles: List<VehicleEntity>)

    @Update
    suspend fun updateVehicle(vehicle: VehicleEntity)

    @Delete
    suspend fun deleteVehicle(vehicle: VehicleEntity)

    @Query("DELETE FROM vehicles WHERE id = :vehicleId")
    suspend fun deleteVehicleById(vehicleId: String)

    @Query("DELETE FROM vehicles")
    suspend fun clearAll()

    @Query("DELETE FROM vehicles WHERE cachedAt < :timestamp")
    suspend fun deleteOldCache(timestamp: Long)
}

