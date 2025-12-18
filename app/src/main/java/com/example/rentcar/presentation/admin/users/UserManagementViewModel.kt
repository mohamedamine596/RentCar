package com.example.rentcar.presentation.admin.users

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rentcar.data.local.dao.UserDao
import com.example.rentcar.data.mapper.toUser
import com.example.rentcar.domain.model.User
import com.example.rentcar.domain.model.UserRole
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class UserManagementState(
    val users: List<User> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val selectedUser: User? = null,
    val searchQuery: String = "",
    val filterRole: UserRole? = null,
    val operationSuccess: Boolean = false,
    val operationMessage: String? = null
)

@HiltViewModel
class UserManagementViewModel @Inject constructor(
    private val userDao: UserDao
) : ViewModel() {

    private val _state = MutableStateFlow(UserManagementState())
    val state: StateFlow<UserManagementState> = _state.asStateFlow()

    init {
        loadUsers()
    }

    fun loadUsers() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)

            try {
                // Charger les utilisateurs mockés pour avoir des données de test
                val mockUsers = generateMockUsers().toMutableList()

                // Charger les vrais utilisateurs depuis Room Database
                userDao.getAllUsers().collect { userEntities ->
                    val realUsers = userEntities.map { it.toUser() }

                    // Combiner mock + vrais utilisateurs
                    val allUsers = (mockUsers + realUsers).distinctBy { it.id }

                    val filteredUsers = filterUsers(allUsers)

                    _state.value = _state.value.copy(
                        users = filteredUsers,
                        isLoading = false,
                        error = null
                    )
                }
            } catch (e: Exception) {
                android.util.Log.e("UserManagementViewModel", "Error loading users", e)
                // En cas d'erreur, afficher au moins les utilisateurs mockés
                val mockUsers = generateMockUsers()
                val filteredUsers = filterUsers(mockUsers)

                _state.value = _state.value.copy(
                    users = filteredUsers,
                    isLoading = false,
                    error = e.localizedMessage
                )
            }
        }
    }

    fun updateSearchQuery(query: String) {
        _state.value = _state.value.copy(searchQuery = query)
        loadUsers()
    }

    fun updateFilterRole(role: UserRole?) {
        _state.value = _state.value.copy(filterRole = role)
        loadUsers()
    }

    fun updateUserRole(userId: String, newRole: UserRole) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)

            // Simuler la mise à jour
            kotlinx.coroutines.delay(500)

            val updatedUsers = _state.value.users.map { user ->
                if (user.id == userId) {
                    user.copy(role = newRole)
                } else {
                    user
                }
            }

            _state.value = _state.value.copy(
                users = updatedUsers,
                isLoading = false,
                operationSuccess = true,
                operationMessage = "Rôle utilisateur mis à jour"
            )

            kotlinx.coroutines.delay(2000)
            clearOperationMessage()
        }
    }

    fun deleteUser(userId: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)

            // Simuler la suppression
            kotlinx.coroutines.delay(500)

            val updatedUsers = _state.value.users.filter { it.id != userId }

            _state.value = _state.value.copy(
                users = updatedUsers,
                isLoading = false,
                operationSuccess = true,
                operationMessage = "Utilisateur supprimé avec succès"
            )

            kotlinx.coroutines.delay(2000)
            clearOperationMessage()
        }
    }

    fun selectUser(user: User?) {
        _state.value = _state.value.copy(selectedUser = user)
    }

    fun clearOperationMessage() {
        _state.value = _state.value.copy(operationSuccess = false, operationMessage = null)
    }

    private fun filterUsers(users: List<User>): List<User> {
        var filtered = users

        // Filter by role
        _state.value.filterRole?.let { role ->
            filtered = filtered.filter { it.role == role }
        }

        // Filter by search query
        if (_state.value.searchQuery.isNotBlank()) {
            val query = _state.value.searchQuery.lowercase()
            filtered = filtered.filter { user ->
                user.firstName.lowercase().contains(query) ||
                user.lastName.lowercase().contains(query) ||
                user.email.lowercase().contains(query) ||
                user.phone.lowercase().contains(query)
            }
        }

        return filtered
    }

    private fun generateMockUsers(): List<User> {
        return listOf(
            User(
                id = "user_1",
                email = "john.doe@customer.com",
                firstName = "John",
                lastName = "Doe",
                phone = "+33 6 12 34 56 78",
                role = UserRole.CUSTOMER,
                profileImageUrl = null,
                createdAt = "2024-01-15T10:00:00Z"
            ),
            User(
                id = "user_2",
                email = "jane.smith@customer.com",
                firstName = "Jane",
                lastName = "Smith",
                phone = "+33 6 23 45 67 89",
                role = UserRole.CUSTOMER,
                profileImageUrl = null,
                createdAt = "2024-02-20T14:30:00Z"
            ),
            User(
                id = "user_3",
                email = "mike.johnson@staff.com",
                firstName = "Mike",
                lastName = "Johnson",
                phone = "+33 6 34 56 78 90",
                role = UserRole.STAFF,
                profileImageUrl = null,
                createdAt = "2024-01-10T09:00:00Z"
            ),
            User(
                id = "user_4",
                email = "sarah.williams@customer.com",
                firstName = "Sarah",
                lastName = "Williams",
                phone = "+33 6 45 67 89 01",
                role = UserRole.CUSTOMER,
                profileImageUrl = null,
                createdAt = "2024-03-05T11:15:00Z"
            ),
            User(
                id = "user_5",
                email = "david.brown@staff.com",
                firstName = "David",
                lastName = "Brown",
                phone = "+33 6 56 78 90 12",
                role = UserRole.STAFF,
                profileImageUrl = null,
                createdAt = "2024-02-01T08:45:00Z"
            ),
            User(
                id = "user_6",
                email = "emma.davis@customer.com",
                firstName = "Emma",
                lastName = "Davis",
                phone = "+33 6 67 89 01 23",
                role = UserRole.CUSTOMER,
                profileImageUrl = null,
                createdAt = "2024-04-12T16:20:00Z"
            ),
            User(
                id = "user_7",
                email = "admin@rentcar.com",
                firstName = "Admin",
                lastName = "User",
                phone = "+33 6 78 90 12 34",
                role = UserRole.ADMIN,
                profileImageUrl = null,
                createdAt = "2024-01-01T00:00:00Z"
            ),
            User(
                id = "user_8",
                email = "robert.miller@customer.com",
                firstName = "Robert",
                lastName = "Miller",
                phone = "+33 6 89 01 23 45",
                role = UserRole.CUSTOMER,
                profileImageUrl = null,
                createdAt = "2024-05-18T13:00:00Z"
            )
        )
    }
}

