package com.example.rentcar.data.remote.mock

import com.example.rentcar.data.remote.dto.*
import com.example.rentcar.domain.model.VehicleStatus
import kotlinx.coroutines.delay
import java.util.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockDataService @Inject constructor() {

    private val mockUsers = mutableMapOf<String, UserDto>()
    private val mockVehicles = generateMockVehicles().toMutableList()
    private val mockBookings = mutableListOf<BookingDto>()
    private val mockReviews = mutableListOf<ReviewDto>()

    init {
        // Pre-populate with demo users
        mockUsers["demo@customer.com"] = UserDto(
            id = "user_1",
            email = "demo@customer.com",
            firstName = "John",
            lastName = "Doe",
            phone = "+1234567890",
            role = "CUSTOMER",
            profileImageUrl = "https://via.placeholder.com/150",
            createdAt = "2024-01-01T00:00:00Z"
        )

        mockUsers["demo@staff.com"] = UserDto(
            id = "user_2",
            email = "demo@staff.com",
            firstName = "Jane",
            lastName = "Smith",
            phone = "+1234567891",
            role = "STAFF",
            profileImageUrl = "https://via.placeholder.com/150",
            createdAt = "2024-01-01T00:00:00Z"
        )

        mockUsers["demo@admin.com"] = UserDto(
            id = "user_3",
            email = "demo@admin.com",
            firstName = "Admin",
            lastName = "User",
            phone = "+1234567892",
            role = "ADMIN",
            profileImageUrl = "https://via.placeholder.com/150",
            createdAt = "2024-01-01T00:00:00Z"
        )
    }

    suspend fun login(email: String, password: String): AuthResponse? {
        android.util.Log.d("MockDataService", "=== LOGIN ATTEMPT ===")
        android.util.Log.d("MockDataService", "Email: $email")
        android.util.Log.d("MockDataService", "Password: ${password.take(3)}***")
        android.util.Log.d("MockDataService", "Available users: ${mockUsers.keys}")

        delay(1000) // Simulate network delay

        val user = mockUsers[email]

        if (user == null) {
            android.util.Log.e("MockDataService", "User not found for email: $email")
            return null
        }

        // Simple mock: password should be "password123"
        if (password != "password123") {
            android.util.Log.e("MockDataService", "Invalid password for email: $email")
            return null
        }

        android.util.Log.d("MockDataService", "Login successful for: ${user.firstName} ${user.lastName} (${user.role})")

        return AuthResponse(
            token = "mock_jwt_token_${UUID.randomUUID()}",
            user = user
        )
    }

    suspend fun register(request: RegisterRequest): AuthResponse {
        delay(1000)

        val newUser = UserDto(
            id = "user_${UUID.randomUUID()}",
            email = request.email,
            firstName = request.firstName,
            lastName = request.lastName,
            phone = request.phone,
            role = "CUSTOMER",
            profileImageUrl = null,
            createdAt = System.currentTimeMillis().toString()
        )

        mockUsers[request.email] = newUser

        return AuthResponse(
            token = "mock_jwt_token_${UUID.randomUUID()}",
            user = newUser
        )
    }

    suspend fun getAllVehicles(
        category: String? = null,
        minPrice: Double? = null,
        maxPrice: Double? = null
    ): List<VehicleDto> {
        delay(800)

        var filtered = mockVehicles.toList()

        category?.let { cat ->
            filtered = filtered.filter { it.category == cat }
        }

        minPrice?.let { min ->
            filtered = filtered.filter { it.pricePerDay >= min }
        }

        maxPrice?.let { max ->
            filtered = filtered.filter { it.pricePerDay <= max }
        }

        return filtered
    }

    suspend fun getVehicleById(id: String): VehicleDto? {
        delay(500)
        return mockVehicles.find { it.id == id }
    }

    suspend fun getFeaturedVehicles(): List<VehicleDto> {
        delay(600)
        return mockVehicles.filter { it.rating >= 4.5 }.take(5)
    }

    suspend fun getRecommendedVehicles(): List<VehicleDto> {
        delay(600)
        return mockVehicles.shuffled().take(6)
    }

    suspend fun createBooking(request: CreateBookingRequest, userId: String): BookingDto {
        delay(1000)

        val vehicle = mockVehicles.find { it.id == request.vehicleId }
            ?: throw Exception("Vehicle not found")

        val insuranceCost = if (request.hasInsurance) 15.0 * calculateDays(request.startDate, request.endDate) else 0.0
        val subtotal = vehicle.pricePerDay * calculateDays(request.startDate, request.endDate)
        val tax = subtotal * 0.08
        val total = subtotal + insuranceCost + tax

        val booking = BookingDto(
            id = "booking_${UUID.randomUUID()}",
            userId = userId,
            vehicleId = request.vehicleId,
            vehicle = vehicle,
            startDate = request.startDate,
            endDate = request.endDate,
            pickupLocation = request.pickupLocation,
            dropoffLocation = request.dropoffLocation,
            totalDays = calculateDays(request.startDate, request.endDate),
            pricePerDay = vehicle.pricePerDay,
            subtotal = subtotal,
            insuranceCost = insuranceCost,
            tax = tax,
            totalPrice = total,
            status = "PENDING",
            paymentStatus = "PENDING",
            hasInsurance = request.hasInsurance,
            createdAt = System.currentTimeMillis().toString(),
            updatedAt = System.currentTimeMillis().toString()
        )

        mockBookings.add(booking)
        return booking
    }

    suspend fun getUserBookings(userId: String): List<BookingDto> {
        delay(700)
        return mockBookings.filter { it.userId == userId }
    }

    suspend fun createReview(request: CreateReviewRequest, userId: String, userName: String): ReviewDto {
        delay(800)

        val review = ReviewDto(
            id = "review_${UUID.randomUUID()}",
            userId = userId,
            userName = userName,
            userImageUrl = null,
            vehicleId = request.vehicleId,
            bookingId = request.bookingId,
            rating = request.rating,
            comment = request.comment,
            createdAt = System.currentTimeMillis().toString(),
            helpful = 0
        )

        mockReviews.add(review)
        return review
    }

    suspend fun getVehicleReviews(vehicleId: String): List<ReviewDto> {
        delay(600)
        return mockReviews.filter { it.vehicleId == vehicleId }
    }

    private fun calculateDays(startDate: String, endDate: String): Int {
        // Simple calculation - in real app, use proper date parsing
        return 3 // Mock
    }

    // CRUD Operations for Vehicles
    suspend fun addVehicle(vehicle: com.example.rentcar.data.local.entity.VehicleEntity) {
        delay(800)
        val vehicleDto = VehicleDto(
            id = vehicle.id,
            name = vehicle.name,
            brand = vehicle.brand,
            model = vehicle.model,
            year = vehicle.year,
            category = vehicle.category,
            pricePerDay = vehicle.pricePerDay,
            imageUrl = vehicle.imageUrl,
            images = vehicle.images,
            description = vehicle.description,
            seats = vehicle.seats,
            transmission = vehicle.transmission,
            fuelType = vehicle.fuelType,
            mileage = vehicle.mileage,
            features = vehicle.features,
            rating = vehicle.rating,
            reviewCount = vehicle.reviewCount,
            status = vehicle.status,
            location = vehicle.location,
            licensePlate = vehicle.licensePlate
        )
        mockVehicles.add(vehicleDto)
    }

    suspend fun updateVehicle(vehicle: com.example.rentcar.data.local.entity.VehicleEntity) {
        delay(800)
        val index = mockVehicles.indexOfFirst { it.id == vehicle.id }
        if (index != -1) {
            val vehicleDto = VehicleDto(
                id = vehicle.id,
                name = vehicle.name,
                brand = vehicle.brand,
                model = vehicle.model,
                year = vehicle.year,
                category = vehicle.category,
                pricePerDay = vehicle.pricePerDay,
                imageUrl = vehicle.imageUrl,
                images = vehicle.images,
                description = vehicle.description,
                seats = vehicle.seats,
                transmission = vehicle.transmission,
                fuelType = vehicle.fuelType,
                mileage = vehicle.mileage,
                features = vehicle.features,
                rating = vehicle.rating,
                reviewCount = vehicle.reviewCount,
                status = vehicle.status,
                location = vehicle.location,
                licensePlate = vehicle.licensePlate
            )
            mockVehicles[index] = vehicleDto
        }
    }

    suspend fun deleteVehicle(vehicleId: String) {
        delay(600)
        mockVehicles.removeIf { it.id == vehicleId }
    }

    private fun generateMockVehicles(): List<VehicleDto> {
        return listOf(
            VehicleDto(
                id = "vehicle_1",
                name = "Toyota Corolla 2023",
                brand = "Toyota",
                model = "Corolla",
                year = 2023,
                category = "Sedan",
                pricePerDay = 45.0,
                imageUrl = "https://via.placeholder.com/400x300?text=Toyota+Corolla",
                images = listOf(
                    "https://via.placeholder.com/400x300?text=Toyota+Corolla",
                    "https://via.placeholder.com/400x300?text=Interior",
                    "https://via.placeholder.com/400x300?text=Side+View"
                ),
                description = "Reliable and fuel-efficient sedan, perfect for city driving and long trips.",
                seats = 5,
                transmission = "Automatic",
                fuelType = "Gasoline",
                mileage = 35.5,
                features = listOf("Bluetooth", "Backup Camera", "Apple CarPlay", "Cruise Control"),
                rating = 4.7,
                reviewCount = 128,
                status = "AVAILABLE",
                location = "Downtown Branch",
                licensePlate = "ABC-1234"
            ),
            VehicleDto(
                id = "vehicle_2",
                name = "Honda CR-V 2024",
                brand = "Honda",
                model = "CR-V",
                year = 2024,
                category = "SUV",
                pricePerDay = 75.0,
                imageUrl = "https://via.placeholder.com/400x300?text=Honda+CR-V",
                images = listOf("https://via.placeholder.com/400x300?text=Honda+CR-V"),
                description = "Spacious SUV with advanced safety features and comfortable interior.",
                seats = 7,
                transmission = "Automatic",
                fuelType = "Hybrid",
                mileage = 40.0,
                features = listOf("Sunroof", "Leather Seats", "Navigation", "Lane Assist", "Adaptive Cruise"),
                rating = 4.8,
                reviewCount = 95,
                status = "AVAILABLE",
                location = "Airport Branch",
                licensePlate = "XYZ-5678"
            ),
            VehicleDto(
                id = "vehicle_3",
                name = "BMW 3 Series 2023",
                brand = "BMW",
                model = "3 Series",
                year = 2023,
                category = "Luxury",
                pricePerDay = 120.0,
                imageUrl = "https://via.placeholder.com/400x300?text=BMW+3+Series",
                images = listOf("https://via.placeholder.com/400x300?text=BMW+3+Series"),
                description = "Premium luxury sedan with exceptional performance and comfort.",
                seats = 5,
                transmission = "Automatic",
                fuelType = "Gasoline",
                mileage = 28.0,
                features = listOf("Premium Sound", "Heated Seats", "Panoramic Roof", "Sport Mode", "Parking Assist"),
                rating = 4.9,
                reviewCount = 67,
                status = "AVAILABLE",
                location = "Downtown Branch",
                licensePlate = "LUX-9999"
            ),
            VehicleDto(
                id = "vehicle_4",
                name = "Ford Mustang 2024",
                brand = "Ford",
                model = "Mustang",
                year = 2024,
                category = "Sports",
                pricePerDay = 150.0,
                imageUrl = "https://via.placeholder.com/400x300?text=Ford+Mustang",
                images = listOf("https://via.placeholder.com/400x300?text=Ford+Mustang"),
                description = "Iconic American muscle car with thrilling performance.",
                seats = 4,
                transmission = "Manual",
                fuelType = "Gasoline",
                mileage = 22.0,
                features = listOf("Sport Exhaust", "Performance Package", "Track Mode", "Premium Audio"),
                rating = 4.6,
                reviewCount = 54,
                status = "AVAILABLE",
                location = "Downtown Branch",
                licensePlate = "SPT-2024"
            ),
            VehicleDto(
                id = "vehicle_5",
                name = "Tesla Model 3 2024",
                brand = "Tesla",
                model = "Model 3",
                year = 2024,
                category = "Luxury",
                pricePerDay = 95.0,
                imageUrl = "https://via.placeholder.com/400x300?text=Tesla+Model+3",
                images = listOf("https://via.placeholder.com/400x300?text=Tesla+Model+3"),
                description = "Electric luxury sedan with autopilot and cutting-edge technology.",
                seats = 5,
                transmission = "Automatic",
                fuelType = "Electric",
                mileage = 0.0,
                features = listOf("Autopilot", "Supercharger Access", "Premium Interior", "Glass Roof", "App Control"),
                rating = 4.9,
                reviewCount = 142,
                status = "AVAILABLE",
                location = "Airport Branch",
                licensePlate = "TSLA-3000"
            ),
            VehicleDto(
                id = "vehicle_6",
                name = "Hyundai Elantra 2023",
                brand = "Hyundai",
                model = "Elantra",
                year = 2023,
                category = "Compact",
                pricePerDay = 35.0,
                imageUrl = "https://via.placeholder.com/400x300?text=Hyundai+Elantra",
                images = listOf("https://via.placeholder.com/400x300?text=Hyundai+Elantra"),
                description = "Affordable and stylish compact car, great for budget-conscious travelers.",
                seats = 5,
                transmission = "Automatic",
                fuelType = "Gasoline",
                mileage = 38.0,
                features = listOf("Bluetooth", "USB Ports", "Keyless Entry", "Air Conditioning"),
                rating = 4.5,
                reviewCount = 89,
                status = "AVAILABLE",
                location = "Downtown Branch",
                licensePlate = "ECO-4567"
            ),
            VehicleDto(
                id = "vehicle_7",
                name = "Chevrolet Tahoe 2024",
                brand = "Chevrolet",
                model = "Tahoe",
                year = 2024,
                category = "SUV",
                pricePerDay = 110.0,
                imageUrl = "https://via.placeholder.com/400x300?text=Chevrolet+Tahoe",
                images = listOf("https://via.placeholder.com/400x300?text=Chevrolet+Tahoe"),
                description = "Full-size SUV with spacious interior, perfect for family trips.",
                seats = 8,
                transmission = "Automatic",
                fuelType = "Gasoline",
                mileage = 20.0,
                features = listOf("Third Row", "4WD", "Towing Package", "Rear Entertainment", "Power Liftgate"),
                rating = 4.7,
                reviewCount = 76,
                status = "AVAILABLE",
                location = "Airport Branch",
                licensePlate = "FAM-8888"
            ),
            VehicleDto(
                id = "vehicle_8",
                name = "Mazda MX-5 Miata 2023",
                brand = "Mazda",
                model = "MX-5 Miata",
                year = 2023,
                category = "Sports",
                pricePerDay = 85.0,
                imageUrl = "https://via.placeholder.com/400x300?text=Mazda+MX-5",
                images = listOf("https://via.placeholder.com/400x300?text=Mazda+MX-5"),
                description = "Lightweight roadster that delivers pure driving pleasure.",
                seats = 2,
                transmission = "Manual",
                fuelType = "Gasoline",
                mileage = 30.0,
                features = listOf("Convertible Top", "Sport Suspension", "Bose Audio", "Leather Steering Wheel"),
                rating = 4.8,
                reviewCount = 43,
                status = "AVAILABLE",
                location = "Downtown Branch",
                licensePlate = "FUN-2023"
            )
        )
    }
}

