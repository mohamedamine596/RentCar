package com.example.rentcar.domain.model

data class DashboardStats(
    val totalRevenue: Double,
    val totalBookings: Int,
    val activeRentals: Int,
    val availableVehicles: Int,
    val revenueChange: Double,
    val bookingsChange: Double
)

data class AIAnalytics(
    val demandPrediction: Map<String, Double>,
    val popularVehicles: List<Vehicle>,
    val revenueInsights: List<String>,
    val recommendations: List<String>
)

data class VehicleInspection(
    val id: String,
    val vehicleId: String,
    val inspectorId: String,
    val checklistItems: List<InspectionItem>,
    val photos: List<String>,
    val damageReport: String?,
    val status: InspectionStatus,
    val createdAt: String
)

data class InspectionItem(
    val name: String,
    val isChecked: Boolean,
    val notes: String? = null
)

enum class InspectionStatus {
    PASSED,
    FAILED,
    NEEDS_REPAIR
}

