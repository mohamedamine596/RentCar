package com.example.rentcar.data.mapper

import com.example.rentcar.data.local.entity.VehicleEntity
import com.example.rentcar.data.remote.dto.VehicleDto
import com.example.rentcar.domain.model.Vehicle
import com.example.rentcar.domain.model.VehicleStatus

fun VehicleDto.toVehicle(): Vehicle {
    return Vehicle(
        id = id,
        name = name,
        brand = brand,
        model = model,
        year = year,
        category = category,
        pricePerDay = pricePerDay,
        imageUrl = imageUrl,
        images = images,
        description = description,
        seats = seats,
        transmission = transmission,
        fuelType = fuelType,
        mileage = mileage,
        features = features,
        rating = rating,
        reviewCount = reviewCount,
        status = VehicleStatus.valueOf(status),
        location = location,
        licensePlate = licensePlate
    )
}

fun VehicleDto.toVehicleEntity(): VehicleEntity {
    return VehicleEntity(
        id = id,
        name = name,
        brand = brand,
        model = model,
        year = year,
        category = category,
        pricePerDay = pricePerDay,
        imageUrl = imageUrl,
        images = images,
        description = description,
        seats = seats,
        transmission = transmission,
        fuelType = fuelType,
        mileage = mileage,
        features = features,
        rating = rating,
        reviewCount = reviewCount,
        status = status,
        location = location,
        licensePlate = licensePlate
    )
}

fun VehicleEntity.toVehicle(): Vehicle {
    return Vehicle(
        id = id,
        name = name,
        brand = brand,
        model = model,
        year = year,
        category = category,
        pricePerDay = pricePerDay,
        imageUrl = imageUrl,
        images = images,
        description = description,
        seats = seats,
        transmission = transmission,
        fuelType = fuelType,
        mileage = mileage,
        features = features,
        rating = rating,
        reviewCount = reviewCount,
        status = VehicleStatus.valueOf(status),
        location = location,
        licensePlate = licensePlate
    )
}

fun Vehicle.toVehicleEntity(): VehicleEntity {
    return VehicleEntity(
        id = id,
        name = name,
        brand = brand,
        model = model,
        year = year,
        category = category,
        pricePerDay = pricePerDay,
        imageUrl = imageUrl,
        images = images,
        description = description,
        seats = seats,
        transmission = transmission,
        fuelType = fuelType,
        mileage = mileage,
        features = features,
        rating = rating,
        reviewCount = reviewCount,
        status = status.name,
        location = location,
        licensePlate = licensePlate
    )
}

