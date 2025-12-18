package com.example.rentcar.presentation.staff.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rentcar.core.util.Resource
import com.example.rentcar.domain.model.User
import com.example.rentcar.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class StaffDashboardState(
    val user: User? = null,
    val isLoading: Boolean = false,
    val isLoggingOut: Boolean = false,
    val error: String? = null,
    val logoutSuccess: Boolean = false
)

@HiltViewModel
class StaffDashboardViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow(StaffDashboardState())
    val state: StateFlow<StaffDashboardState> = _state.asStateFlow()

    init {
        loadUserProfile()
    }

    private fun loadUserProfile() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            authRepository.getCurrentUser().collect { user ->
                _state.value = _state.value.copy(
                    user = user,
                    isLoading = false
                )
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoggingOut = true, error = null)

            authRepository.logout().collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = _state.value.copy(isLoggingOut = true)
                    }
                    is Resource.Success -> {
                        _state.value = _state.value.copy(
                            isLoggingOut = false,
                            logoutSuccess = true
                        )
                    }
                    is Resource.Error -> {
                        _state.value = _state.value.copy(
                            isLoggingOut = false,
                            error = result.message ?: "Échec de la déconnexion"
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

