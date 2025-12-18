package com.example.rentcar.presentation.admin.rentals

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rentcar.core.util.Resource
import com.example.rentcar.data.local.dao.UserDao
import com.example.rentcar.data.local.dao.VehicleDao
import com.example.rentcar.data.mapper.toUser
import com.example.rentcar.data.mapper.toVehicle
import com.example.rentcar.domain.model.Booking
import com.example.rentcar.domain.model.BookingStatus
import com.example.rentcar.domain.repository.BookingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RentalManagementState(
    val rentals: List<Booking> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val selectedRental: Booking? = null,
    val searchQuery: String = "",
    val filterStatus: BookingStatus? = null,
    val operationSuccess: Boolean = false,
    val operationMessage: String? = null
)

@HiltViewModel
class RentalManagementViewModel @Inject constructor(
    private val bookingRepository: BookingRepository,
    private val userDao: UserDao,
    private val vehicleDao: VehicleDao
) : ViewModel() {

    private val _state = MutableStateFlow(RentalManagementState())
    val state: StateFlow<RentalManagementState> = _state.asStateFlow()

    init {
        loadRentals()
    }

    fun loadRentals() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)

            try {
                // Charger toutes les réservations depuis la base de données
                val allBookings = mutableListOf<Booking>()

                // D'abord ajouter les réservations mockées pour avoir des données de test
                allBookings.addAll(generateMockRentals())

                // Ensuite charger les vraies réservations de la base de données
                bookingRepository.getAllBookings().collect { result ->
                    when (result) {
                        is Resource.Loading -> {
                            _state.value = _state.value.copy(isLoading = true)
                        }
                        is Resource.Success -> {
                            result.data?.let { realBookings ->
                                // Enrichir chaque réservation avec le nom de l'utilisateur et du véhicule
                                val enrichedBookings = realBookings.map { booking ->
                                    enrichBookingWithNames(booking)
                                }
                                allBookings.addAll(enrichedBookings)
                            }

                            val filteredRentals = filterRentals(allBookings.distinctBy { it.id })

                            _state.value = _state.value.copy(
                                rentals = filteredRentals,
                                isLoading = false,
                                error = null
                            )
                        }
                        is Resource.Error -> {
                            // En cas d'erreur, afficher au moins les données mockées
                            val filteredRentals = filterRentals(allBookings.distinctBy { it.id })

                            _state.value = _state.value.copy(
                                rentals = filteredRentals,
                                isLoading = false,
                                error = result.message
                            )
                        }
                    }
                }
            } catch (e: Exception) {
                android.util.Log.e("RentalManagementVM", "Error loading rentals", e)
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = e.localizedMessage
                )
            }
        }
    }

    private suspend fun enrichBookingWithNames(booking: Booking): Booking {
        // Récupérer le nom de l'utilisateur
        val userName = try {
            val userEntity = userDao.getUserById(booking.userId).firstOrNull()
            if (userEntity != null) {
                "${userEntity.firstName} ${userEntity.lastName}"
            } else {
                "Utilisateur #${booking.userId.take(8)}"
            }
        } catch (e: Exception) {
            "Utilisateur inconnu"
        }

        // Récupérer le nom du véhicule
        val vehicleName = try {
            val vehicleEntity = vehicleDao.getVehicleById(booking.vehicleId).firstOrNull()
            vehicleEntity?.name ?: "Véhicule #${booking.vehicleId.take(8)}"
        } catch (e: Exception) {
            "Véhicule inconnu"
        }

        return booking.copy(
            userName = userName,
            vehicleName = vehicleName
        )
    }

    fun updateSearchQuery(query: String) {
        _state.value = _state.value.copy(searchQuery = query)
        loadRentals()
    }

    fun updateFilterStatus(status: BookingStatus?) {
        _state.value = _state.value.copy(filterStatus = status)
        loadRentals()
    }

    fun updateRentalStatus(rentalId: String, newStatus: BookingStatus) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)

            // Simuler la mise à jour
            kotlinx.coroutines.delay(500)

            val updatedRentals = _state.value.rentals.map { rental ->
                if (rental.id == rentalId) {
                    rental.copy(status = newStatus)
                } else {
                    rental
                }
            }

            _state.value = _state.value.copy(
                rentals = updatedRentals,
                isLoading = false,
                operationSuccess = true,
                operationMessage = "Statut de location mis à jour"
            )

            kotlinx.coroutines.delay(2000)
            clearOperationMessage()
        }
    }

    fun cancelRental(rentalId: String) {
        updateRentalStatus(rentalId, BookingStatus.CANCELLED)
    }

    fun acceptRental(rentalId: String) {
        updateRentalStatus(rentalId, BookingStatus.CONFIRMED)
    }

    fun rejectRental(rentalId: String) {
        updateRentalStatus(rentalId, BookingStatus.CANCELLED)
    }

    fun selectRental(rental: Booking?) {
        _state.value = _state.value.copy(selectedRental = rental)
    }

    fun clearOperationMessage() {
        _state.value = _state.value.copy(operationSuccess = false, operationMessage = null)
    }

    private fun filterRentals(rentals: List<Booking>): List<Booking> {
        var filtered = rentals

        // Filter by status
        _state.value.filterStatus?.let { status ->
            filtered = filtered.filter { it.status == status }
        }

        // Filter by search query
        if (_state.value.searchQuery.isNotBlank()) {
            val query = _state.value.searchQuery.lowercase()
            filtered = filtered.filter { rental ->
                rental.id.lowercase().contains(query) ||
                rental.userId.lowercase().contains(query) ||
                rental.vehicle?.name?.lowercase()?.contains(query) == true
            }
        }

        return filtered
    }

    private fun generateMockRentals(): List<Booking> {
        return listOf(
            Booking(
                id = "booking_001",
                userId = "user_1",
                vehicleId = "vehicle_1",
                vehicle = null,
                startDate = "2024-12-20",
                endDate = "2024-12-23",
                pickupLocation = "Downtown Branch",
                dropoffLocation = "Airport Branch",
                totalDays = 3,
                pricePerDay = 45.0,
                subtotal = 135.0,
                insuranceCost = 45.0,
                tax = 14.4,
                totalPrice = 194.4,
                status = BookingStatus.CONFIRMED,
                paymentStatus = com.example.rentcar.domain.model.PaymentStatus.SUCCESS,
                hasInsurance = true,
                createdAt = "2024-12-18T10:30:00Z",
                updatedAt = "2024-12-18T10:30:00Z"
            ),
            Booking(
                id = "booking_002",
                userId = "user_2",
                vehicleId = "vehicle_2",
                vehicle = null,
                startDate = "2024-12-19",
                endDate = "2024-12-25",
                pickupLocation = "Airport Branch",
                dropoffLocation = "Downtown Branch",
                totalDays = 6,
                pricePerDay = 75.0,
                subtotal = 450.0,
                insuranceCost = 90.0,
                tax = 43.2,
                totalPrice = 583.2,
                status = BookingStatus.ACTIVE,
                paymentStatus = com.example.rentcar.domain.model.PaymentStatus.SUCCESS,
                hasInsurance = true,
                createdAt = "2024-12-17T14:20:00Z",
                updatedAt = "2024-12-19T09:00:00Z"
            ),
            Booking(
                id = "booking_003",
                userId = "user_3",
                vehicleId = "vehicle_3",
                vehicle = null,
                startDate = "2024-12-15",
                endDate = "2024-12-18",
                pickupLocation = "Downtown Branch",
                dropoffLocation = "Downtown Branch",
                totalDays = 3,
                pricePerDay = 120.0,
                subtotal = 360.0,
                insuranceCost = 0.0,
                tax = 28.8,
                totalPrice = 388.8,
                status = BookingStatus.COMPLETED,
                paymentStatus = com.example.rentcar.domain.model.PaymentStatus.SUCCESS,
                hasInsurance = false,
                createdAt = "2024-12-14T11:00:00Z",
                updatedAt = "2024-12-18T16:00:00Z"
            ),
            Booking(
                id = "booking_004",
                userId = "user_4",
                vehicleId = "vehicle_4",
                vehicle = null,
                startDate = "2024-12-22",
                endDate = "2024-12-24",
                pickupLocation = "Airport Branch",
                dropoffLocation = "Airport Branch",
                totalDays = 2,
                pricePerDay = 150.0,
                subtotal = 300.0,
                insuranceCost = 30.0,
                tax = 26.4,
                totalPrice = 356.4,
                status = BookingStatus.PENDING,
                paymentStatus = com.example.rentcar.domain.model.PaymentStatus.PENDING,
                hasInsurance = true,
                createdAt = "2024-12-18T15:45:00Z",
                updatedAt = "2024-12-18T15:45:00Z"
            ),
            Booking(
                id = "booking_005",
                userId = "user_5",
                vehicleId = "vehicle_5",
                vehicle = null,
                startDate = "2024-12-10",
                endDate = "2024-12-12",
                pickupLocation = "Downtown Branch",
                dropoffLocation = "Airport Branch",
                totalDays = 2,
                pricePerDay = 95.0,
                subtotal = 190.0,
                insuranceCost = 30.0,
                tax = 17.6,
                totalPrice = 237.6,
                status = BookingStatus.CANCELLED,
                paymentStatus = com.example.rentcar.domain.model.PaymentStatus.FAILED,
                hasInsurance = true,
                createdAt = "2024-12-09T09:15:00Z",
                updatedAt = "2024-12-09T12:30:00Z"
            )
        )
    }
}

