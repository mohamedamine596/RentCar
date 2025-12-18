package com.example.rentcar.presentation.customer.booking

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rentcar.core.util.Resource
import com.example.rentcar.domain.model.Booking
import com.example.rentcar.domain.model.Vehicle
import com.example.rentcar.domain.repository.BookingRepository
import com.example.rentcar.domain.repository.VehicleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

data class BookingState(
    val vehicle: Vehicle? = null,
    val startDate: String = "",
    val endDate: String = "",
    val pickupLocation: String = "",
    val dropoffLocation: String = "",
    val hasInsurance: Boolean = false,
    val totalDays: Int = 0,
    val subtotal: Double = 0.0,
    val insuranceCost: Double = 0.0,
    val tax: Double = 0.0,
    val totalPrice: Double = 0.0,
    val isLoading: Boolean = false,
    val isCreatingBooking: Boolean = false,
    val error: String? = null,
    val booking: Booking? = null,
    val bookingSuccess: Boolean = false
)

@HiltViewModel
class BookingViewModel @Inject constructor(
    private val vehicleRepository: VehicleRepository,
    private val bookingRepository: BookingRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(BookingState())
    val state: StateFlow<BookingState> = _state.asStateFlow()

    init {
        val vehicleId = savedStateHandle.get<String>("vehicleId")
        vehicleId?.let { loadVehicle(it) }
    }

    private fun loadVehicle(vehicleId: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)

            vehicleRepository.getVehicleById(vehicleId).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = _state.value.copy(isLoading = true)
                    }
                    is Resource.Success -> {
                        _state.value = _state.value.copy(
                            vehicle = result.data,
                            isLoading = false,
                            error = null,
                            pickupLocation = result.data?.location ?: "",
                            dropoffLocation = result.data?.location ?: ""
                        )
                    }
                    is Resource.Error -> {
                        _state.value = _state.value.copy(
                            isLoading = false,
                            error = result.message ?: "Erreur lors du chargement du véhicule"
                        )
                    }
                }
            }
        }
    }

    fun updateStartDate(date: String) {
        android.util.Log.d("BookingViewModel", "Start date updated: $date")
        _state.value = _state.value.copy(startDate = date)
        calculatePrice()
        checkFormValid()
    }

    fun updateEndDate(date: String) {
        android.util.Log.d("BookingViewModel", "End date updated: $date")
        _state.value = _state.value.copy(endDate = date)
        calculatePrice()
        checkFormValid()
    }

    fun updatePickupLocation(location: String) {
        android.util.Log.d("BookingViewModel", "Pickup location updated: $location")
        _state.value = _state.value.copy(pickupLocation = location)
        checkFormValid()
    }

    fun updateDropoffLocation(location: String) {
        android.util.Log.d("BookingViewModel", "Dropoff location updated: $location")
        _state.value = _state.value.copy(dropoffLocation = location)
        checkFormValid()
    }

    private fun checkFormValid() {
        val state = _state.value
        android.util.Log.d("BookingViewModel", "=== FORM VALIDATION ===")
        android.util.Log.d("BookingViewModel", "Total days: ${state.totalDays}")
        android.util.Log.d("BookingViewModel", "Start date: '${state.startDate}' (blank: ${state.startDate.isBlank()})")
        android.util.Log.d("BookingViewModel", "End date: '${state.endDate}' (blank: ${state.endDate.isBlank()})")
        android.util.Log.d("BookingViewModel", "Pickup: '${state.pickupLocation}' (blank: ${state.pickupLocation.isBlank()})")
        android.util.Log.d("BookingViewModel", "Dropoff: '${state.dropoffLocation}' (blank: ${state.dropoffLocation.isBlank()})")
        android.util.Log.d("BookingViewModel", "Is creating: ${state.isCreatingBooking}")

        val isValid = state.totalDays > 0 &&
                     state.startDate.isNotBlank() &&
                     state.endDate.isNotBlank() &&
                     state.pickupLocation.isNotBlank() &&
                     state.dropoffLocation.isNotBlank() &&
                     !state.isCreatingBooking

        android.util.Log.d("BookingViewModel", "Form is valid: $isValid")
    }

    fun updateInsurance(hasInsurance: Boolean) {
        _state.value = _state.value.copy(hasInsurance = hasInsurance)
        calculatePrice()
    }

    private fun calculatePrice() {
        val vehicle = _state.value.vehicle
        if (vehicle == null) {
            android.util.Log.w("BookingViewModel", "Cannot calculate price: vehicle is null")
            return
        }

        val startDate = _state.value.startDate
        val endDate = _state.value.endDate

        android.util.Log.d("BookingViewModel", "=== CALCULATE PRICE ===")
        android.util.Log.d("BookingViewModel", "Start date: '$startDate'")
        android.util.Log.d("BookingViewModel", "End date: '$endDate'")

        if (startDate.isBlank() || endDate.isBlank()) {
            android.util.Log.w("BookingViewModel", "Dates are blank, skipping calculation")
            return
        }

        try {
            val formatter = DateTimeFormatter.ISO_LOCAL_DATE
            val start = LocalDate.parse(startDate, formatter)
            val end = LocalDate.parse(endDate, formatter)

            val days = ChronoUnit.DAYS.between(start, end).toInt() + 1

            android.util.Log.d("BookingViewModel", "Parsed dates successfully")
            android.util.Log.d("BookingViewModel", "Days: $days")

            if (days > 0) {
                val subtotal = vehicle.pricePerDay * days
                val insurance = if (_state.value.hasInsurance) 15.0 * days else 0.0
                val tax = subtotal * 0.08
                val total = subtotal + insurance + tax

                android.util.Log.d("BookingViewModel", "Price calculated: subtotal=$subtotal, insurance=$insurance, tax=$tax, total=$total")

                _state.value = _state.value.copy(
                    totalDays = days,
                    subtotal = subtotal,
                    insuranceCost = insurance,
                    tax = tax,
                    totalPrice = total
                )
            } else {
                android.util.Log.w("BookingViewModel", "Invalid days: $days (must be > 0)")
            }
        } catch (e: Exception) {
            android.util.Log.e("BookingViewModel", "Error parsing dates: ${e.message}", e)
            // Invalid date format
        }
    }

    fun createBooking() {
        val vehicle = _state.value.vehicle ?: return

        viewModelScope.launch {
            _state.value = _state.value.copy(isCreatingBooking = true, error = null)

            bookingRepository.createBooking(
                vehicleId = vehicle.id,
                startDate = _state.value.startDate,
                endDate = _state.value.endDate,
                pickupLocation = _state.value.pickupLocation,
                dropoffLocation = _state.value.dropoffLocation,
                hasInsurance = _state.value.hasInsurance
            ).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = _state.value.copy(isCreatingBooking = true)
                    }
                    is Resource.Success -> {
                        _state.value = _state.value.copy(
                            isCreatingBooking = false,
                            booking = result.data,
                            bookingSuccess = true
                        )
                    }
                    is Resource.Error -> {
                        _state.value = _state.value.copy(
                            isCreatingBooking = false,
                            error = result.message ?: "Erreur lors de la réservation"
                        )
                    }
                }
            }
        }
    }

    fun clearError() {
        _state.value = _state.value.copy(error = null)
    }
}

