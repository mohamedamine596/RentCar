package com.example.rentcar.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.rentcar.data.local.converter.Converters
import com.example.rentcar.data.local.dao.BookingDao
import com.example.rentcar.data.local.dao.UserDao
import com.example.rentcar.data.local.dao.VehicleDao
import com.example.rentcar.data.local.entity.BookingEntity
import com.example.rentcar.data.local.entity.UserEntity
import com.example.rentcar.data.local.entity.VehicleEntity

@Database(
    entities = [
        UserEntity::class,
        VehicleEntity::class,
        BookingEntity::class
    ],
    version = 2,  // Incrémenté pour l'ajout du champ password
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class RentCarDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun vehicleDao(): VehicleDao
    abstract fun bookingDao(): BookingDao

    companion object {
        const val DATABASE_NAME = "rentcar_database"
    }
}

