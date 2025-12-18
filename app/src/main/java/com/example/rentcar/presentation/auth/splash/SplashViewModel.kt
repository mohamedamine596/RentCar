package com.example.rentcar.presentation.auth.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rentcar.data.local.datastore.PreferencesManager
import com.example.rentcar.domain.model.UserRole
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class SplashDestination {
    data object Onboarding : SplashDestination()
    data object Login : SplashDestination()
    data class Home(val role: UserRole) : SplashDestination()
}

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _destination = MutableStateFlow<SplashDestination?>(null)
    val destination: StateFlow<SplashDestination?> = _destination.asStateFlow()

    init {
        checkInitialDestination()
    }

    private fun checkInitialDestination() {
        viewModelScope.launch {
            delay(2000) // Splash screen delay

            val isOnboardingCompleted = preferencesManager.isOnboardingCompleted.first()
            val authToken = preferencesManager.authToken.first()
            val userRole = preferencesManager.userRole.first()

            _destination.value = when {
                !isOnboardingCompleted -> SplashDestination.Onboarding
                authToken.isNullOrEmpty() -> SplashDestination.Login
                else -> {
                    val role = try {
                        UserRole.valueOf(userRole ?: "CUSTOMER")
                    } catch (e: Exception) {
                        UserRole.CUSTOMER
                    }
                    SplashDestination.Home(role)
                }
            }
        }
    }
}

