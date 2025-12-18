package com.example.rentcar.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.rentcar.presentation.admin.dashboard.AdminDashboardScreen
import com.example.rentcar.presentation.admin.rentals.RentalManagementScreen
import com.example.rentcar.presentation.admin.users.UserManagementScreen
import com.example.rentcar.presentation.admin.vehicles.AddEditVehicleScreen
import com.example.rentcar.presentation.admin.vehicles.VehicleManagementScreen
import com.example.rentcar.presentation.auth.login.LoginScreen
import com.example.rentcar.presentation.auth.onboarding.OnboardingScreen
import com.example.rentcar.presentation.auth.register.RegisterScreen
import com.example.rentcar.presentation.auth.splash.SplashScreen
import com.example.rentcar.presentation.customer.booking.BookingScreen
import com.example.rentcar.presentation.customer.home.CustomerHomeScreen
import com.example.rentcar.presentation.customer.profile.ProfileScreen
import com.example.rentcar.presentation.customer.vehicles.VehicleDetailsScreen
import com.example.rentcar.presentation.customer.vehicles.VehicleListScreen
import com.example.rentcar.presentation.staff.dashboard.StaffDashboardScreen
import com.example.rentcar.presentation.customer.vehicles.VehicleListScreen
import com.example.rentcar.presentation.staff.dashboard.StaffDashboardScreen

@Composable
fun RentCarNavGraph(
    navController: NavHostController = rememberNavController(),
    startDestination: String = Screen.Splash.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // Auth Flow
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToOnboarding = {
                    navController.navigate(Screen.Onboarding.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToCustomerHome = {
                    navController.navigate(Screen.CustomerHome.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToStaffDashboard = {
                    navController.navigate(Screen.StaffDashboard.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToAdminDashboard = {
                    navController.navigate(Screen.AdminDashboard.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                },
                onNavigateToForgotPassword = {
                    navController.navigate(Screen.ForgotPassword.route)
                },
                onNavigateToCustomerHome = {
                    navController.navigate(Screen.CustomerHome.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToStaffDashboard = {
                    navController.navigate(Screen.StaffDashboard.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToAdminDashboard = {
                    navController.navigate(Screen.AdminDashboard.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Register.route) {
            RegisterScreen(
                onNavigateToLogin = {
                    navController.popBackStack()
                },
                onNavigateToHome = {
                    navController.navigate(Screen.CustomerHome.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.ForgotPassword.route) {
            ForgotPasswordScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        // Customer Flow
        composable(Screen.CustomerHome.route) {
            CustomerHomeScreen(
                onNavigateToVehicleDetails = { vehicleId ->
                    navController.navigate(Screen.VehicleDetails.createRoute(vehicleId))
                },
                onNavigateToVehicleList = {
                    navController.navigate(Screen.VehicleList.route)
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route)
                },
                onNavigateToRentals = {
                    navController.navigate(Screen.MyRentals.route)
                },
                onNavigateToNotifications = {
                    navController.navigate(Screen.Notifications.route)
                }
            )
        }

        composable(Screen.VehicleList.route) {
            VehicleListScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDetails = { vehicleId ->
                    navController.navigate(Screen.VehicleDetails.createRoute(vehicleId))
                }
            )
        }

        composable(
            route = Screen.VehicleDetails.route,
            arguments = listOf(navArgument("vehicleId") { type = NavType.StringType })
        ) {
            VehicleDetailsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToBooking = { vehicleId ->
                    navController.navigate(Screen.Booking.createRoute(vehicleId))
                },
                onNavigateToReviews = { vehicleId ->
                    navController.navigate(Screen.Reviews.createRoute(vehicleId))
                }
            )
        }

        composable(
            route = Screen.Booking.route,
            arguments = listOf(navArgument("vehicleId") { type = NavType.StringType })
        ) {
            BookingScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToPayment = { bookingId ->
                    navController.navigate(Screen.Payment.createRoute(bookingId))
                }
            )
        }

        composable(
            route = Screen.Payment.route,
            arguments = listOf(navArgument("bookingId") { type = NavType.StringType })
        ) {
            PaymentScreen(
                onNavigateToRentals = {
                    navController.navigate(Screen.MyRentals.route) {
                        popUpTo(Screen.CustomerHome.route)
                    }
                }
            )
        }

        composable(Screen.MyRentals.route) {
            MyRentalsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToTracking = { bookingId ->
                    navController.navigate(Screen.RentalTracking.createRoute(bookingId))
                },
                onNavigateToReview = { bookingId ->
                    navController.navigate(Screen.WriteReview.createRoute(bookingId))
                }
            )
        }

        composable(
            route = Screen.RentalTracking.route,
            arguments = listOf(navArgument("bookingId") { type = NavType.StringType })
        ) {
            RentalTrackingScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.Reviews.route,
            arguments = listOf(navArgument("vehicleId") { type = NavType.StringType })
        ) {
            ReviewsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.WriteReview.route,
            arguments = listOf(navArgument("bookingId") { type = NavType.StringType })
        ) {
            WriteReviewScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                onNavigateBack = { navController.popBackStack() },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Notifications.route) {
            NotificationsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // Staff Flow
        composable(Screen.StaffDashboard.route) {
            StaffDashboardScreen(
                onNavigateToInspection = { vehicleId ->
                    navController.navigate(Screen.VehicleInspection.createRoute(vehicleId))
                },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = Screen.VehicleInspection.route,
            arguments = listOf(navArgument("vehicleId") { type = NavType.StringType })
        ) {
            VehicleInspectionScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // Admin Flow
        composable(Screen.AdminDashboard.route) {
            AdminDashboardScreen(
                onNavigateToVehicleManagement = {
                    navController.navigate(Screen.VehicleManagement.route)
                },
                onNavigateToRentalManagement = {
                    navController.navigate(Screen.RentalManagement.route)
                },
                onNavigateToAnalytics = {
                    navController.navigate(Screen.AIAnalytics.route)
                },
                onNavigateToUserManagement = {
                    navController.navigate(Screen.UserManagement.route)
                },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.VehicleManagement.route) {
            VehicleManagementScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToAddEdit = { vehicleId ->
                    navController.navigate(Screen.AddEditVehicle.createRoute(vehicleId))
                }
            )
        }

        composable(
            route = "add_edit_vehicle/{vehicleId}",
            arguments = listOf(navArgument("vehicleId") {
                type = NavType.StringType
                nullable = true
                defaultValue = null
            })
        ) { backStackEntry ->
            val vehicleId = backStackEntry.arguments?.getString("vehicleId")
            val actualVehicleId = if (vehicleId == "new" || vehicleId == "null") null else vehicleId

            AddEditVehicleScreen(
                vehicleId = actualVehicleId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.RentalManagement.route) {
            RentalManagementScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.UserManagement.route) {
            UserManagementScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.AIAnalytics.route) {
            AIAnalyticsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}

// Placeholder screens - will be implemented
@Composable fun ForgotPasswordScreen(onNavigateBack: () -> Unit) {}
@Composable fun PaymentScreen(onNavigateToRentals: () -> Unit) {}
@Composable fun MyRentalsScreen(onNavigateBack: () -> Unit, onNavigateToTracking: (String) -> Unit, onNavigateToReview: (String) -> Unit) {}
@Composable fun RentalTrackingScreen(onNavigateBack: () -> Unit) {}
@Composable fun ReviewsScreen(onNavigateBack: () -> Unit) {}
@Composable fun WriteReviewScreen(onNavigateBack: () -> Unit) {}
@Composable fun NotificationsScreen(onNavigateBack: () -> Unit) {}
@Composable fun VehicleInspectionScreen(onNavigateBack: () -> Unit) {}
@Composable fun AIAnalyticsScreen(onNavigateBack: () -> Unit) {}

