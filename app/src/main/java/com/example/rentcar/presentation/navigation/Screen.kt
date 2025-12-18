package com.example.rentcar.presentation.navigation

sealed class Screen(val route: String) {
    // Auth Screens
    data object Splash : Screen("splash")
    data object Onboarding : Screen("onboarding")
    data object Login : Screen("login")
    data object Register : Screen("register")
    data object ForgotPassword : Screen("forgot_password")

    // Customer Screens
    data object CustomerHome : Screen("customer_home")
    data object VehicleList : Screen("vehicle_list")
    data object VehicleDetails : Screen("vehicle_details/{vehicleId}") {
        fun createRoute(vehicleId: String) = "vehicle_details/$vehicleId"
    }
    data object Booking : Screen("booking/{vehicleId}") {
        fun createRoute(vehicleId: String) = "booking/$vehicleId"
    }
    data object Payment : Screen("payment/{bookingId}") {
        fun createRoute(bookingId: String) = "payment/$bookingId"
    }
    data object MyRentals : Screen("my_rentals")
    data object RentalTracking : Screen("rental_tracking/{bookingId}") {
        fun createRoute(bookingId: String) = "rental_tracking/$bookingId"
    }
    data object Reviews : Screen("reviews/{vehicleId}") {
        fun createRoute(vehicleId: String) = "reviews/$vehicleId"
    }
    data object WriteReview : Screen("write_review/{bookingId}") {
        fun createRoute(bookingId: String) = "write_review/$bookingId"
    }
    data object Profile : Screen("profile")
    data object Notifications : Screen("notifications")
    data object Search : Screen("search")

    // Staff Screens
    data object StaffDashboard : Screen("staff_dashboard")
    data object VehicleInspection : Screen("vehicle_inspection/{vehicleId}") {
        fun createRoute(vehicleId: String) = "vehicle_inspection/$vehicleId"
    }

    // Admin Screens
    data object AdminDashboard : Screen("admin_dashboard")
    data object VehicleManagement : Screen("vehicle_management")
    data object AddEditVehicle : Screen("add_edit_vehicle/{vehicleId?}") {
        fun createRoute(vehicleId: String? = null) = "add_edit_vehicle/${vehicleId ?: "new"}"
    }
    data object RentalManagement : Screen("rental_management")
    data object UserManagement : Screen("user_management")
    data object AIAnalytics : Screen("ai_analytics")
}

