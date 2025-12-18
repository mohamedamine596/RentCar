package com.example.rentcar.data.repository

import com.example.rentcar.core.util.Resource
import com.example.rentcar.data.local.dao.UserDao
import com.example.rentcar.data.local.datastore.PreferencesManager
import com.example.rentcar.data.mapper.toUser
import com.example.rentcar.data.mapper.toUserEntity
import com.example.rentcar.data.remote.dto.ForgotPasswordRequest
import com.example.rentcar.data.remote.dto.LoginRequest
import com.example.rentcar.data.remote.dto.RegisterRequest
import com.example.rentcar.data.remote.mock.MockDataService
import com.example.rentcar.domain.model.User
import com.example.rentcar.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val mockDataService: MockDataService,
    private val userDao: UserDao,
    private val preferencesManager: PreferencesManager
) : AuthRepository {

    override suspend fun login(email: String, password: String): Flow<Resource<User>> = flow {
        try {
            emit(Resource.Loading())

            android.util.Log.d("AuthRepository", "=== LOGIN ATTEMPT ===")
            android.util.Log.d("AuthRepository", "Email: $email")
            android.util.Log.d("AuthRepository", "Password length: ${password.length}")

            // D'abord, vérifier si l'utilisateur existe dans la base de données locale (Room)
            val cachedUser = userDao.getUserByEmail(email)

            android.util.Log.d("AuthRepository", "Cached user found: ${cachedUser != null}")

            if (cachedUser != null) {
                // Utilisateur trouvé dans la DB locale (compte créé via inscription)
                android.util.Log.d("AuthRepository", "User found in Room DB: ${cachedUser.email}")
                android.util.Log.d("AuthRepository", "Has password: ${cachedUser.password != null}")
                android.util.Log.d("AuthRepository", "Stored password: ${cachedUser.password}")
                android.util.Log.d("AuthRepository", "Input password: $password")
                android.util.Log.d("AuthRepository", "Passwords match: ${cachedUser.password == password}")

                // Vérifier le mot de passe
                val isPasswordValid = if (cachedUser.password != null) {
                    // Vérifier avec le mot de passe stocké
                    cachedUser.password == password
                } else {
                    // Ancien compte sans password stocké (comptes démo), accepter password123
                    password == "password123"
                }

                if (isPasswordValid) {
                    val user = cachedUser.toUser()

                    // Générer un nouveau token
                    val token = "mock_jwt_token_${java.util.UUID.randomUUID()}"

                    // Sauvegarder les infos de session
                    preferencesManager.saveAuthToken(token)
                    preferencesManager.saveUserId(user.id)
                    preferencesManager.saveUserRole(user.role.name)

                    android.util.Log.d("AuthRepository", "✅ Login successful (from Room DB): ${user.email}")
                    emit(Resource.Success(user))
                    return@flow
                } else {
                    android.util.Log.e("AuthRepository", "❌ Invalid password for user: ${cachedUser.email}")
                    emit(Resource.Error("Invalid credentials"))
                    return@flow
                }
            }

            android.util.Log.d("AuthRepository", "User not in Room DB, trying MockDataService...")

            // Si pas trouvé dans Room, essayer avec MockDataService (comptes démo)
            val response = mockDataService.login(email, password)

            if (response != null) {
                val user = response.user.toUser()

                // Save token and user info
                preferencesManager.saveAuthToken(response.token)
                preferencesManager.saveUserId(user.id)
                preferencesManager.saveUserRole(user.role.name)

                // Cache user locally WITH PASSWORD for future logins
                val userEntity = response.user.toUserEntity().copy(password = password)
                userDao.insertUser(userEntity)

                android.util.Log.d("AuthRepository", "✅ Login successful (from MockService): ${user.email}")
                emit(Resource.Success(user))
            } else {
                android.util.Log.e("AuthRepository", "❌ User not found in MockDataService")
                emit(Resource.Error("Invalid credentials"))
            }
        } catch (e: Exception) {
            android.util.Log.e("AuthRepository", "❌ Login error", e)
            emit(Resource.Error(e.localizedMessage ?: "An error occurred during login"))
        }
    }

    override suspend fun register(
        email: String,
        password: String,
        firstName: String,
        lastName: String,
        phone: String
    ): Flow<Resource<User>> = flow {
        try {
            emit(Resource.Loading())

            android.util.Log.d("AuthRepository", "=== REGISTRATION ATTEMPT ===")
            android.util.Log.d("AuthRepository", "Email: $email")
            android.util.Log.d("AuthRepository", "Password: $password")
            android.util.Log.d("AuthRepository", "Name: $firstName $lastName")

            val request = RegisterRequest(email, password, firstName, lastName, phone)
            val response = mockDataService.register(request)

            val user = response.user.toUser()

            // Save token and user info
            preferencesManager.saveAuthToken(response.token)
            preferencesManager.saveUserId(user.id)
            preferencesManager.saveUserRole(user.role.name)

            // Cache user locally WITH PASSWORD for future login
            val userEntity = response.user.toUserEntity().copy(password = password)

            android.util.Log.d("AuthRepository", "Saving user to Room DB...")
            android.util.Log.d("AuthRepository", "UserEntity - email: ${userEntity.email}, password: ${userEntity.password}")

            userDao.insertUser(userEntity)

            android.util.Log.d("AuthRepository", "✅ User registered and saved to Room DB: ${user.email}")

            // Vérifier que l'utilisateur a bien été sauvegardé
            val savedUser = userDao.getUserByEmail(email)
            android.util.Log.d("AuthRepository", "Verification - User found in DB: ${savedUser != null}")
            if (savedUser != null) {
                android.util.Log.d("AuthRepository", "Verification - Saved password: ${savedUser.password}")
            }

            emit(Resource.Success(user))
        } catch (e: Exception) {
            android.util.Log.e("AuthRepository", "❌ Registration error", e)
            emit(Resource.Error(e.localizedMessage ?: "An error occurred during registration"))
        }
    }

    override suspend fun forgotPassword(email: String): Flow<Resource<String>> = flow {
        try {
            emit(Resource.Loading())

            kotlinx.coroutines.delay(1000) // Simulate API call

            emit(Resource.Success("Password reset link sent to $email"))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An error occurred"))
        }
    }

    override suspend fun logout(): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())

            // NE PAS effacer les utilisateurs de la DB !
            // Seulement vider les données de session
            preferencesManager.clearAuthData()
            // userDao.clearAll() // ❌ SUPPRIMÉ - cela effaçait tous les comptes !

            android.util.Log.d("AuthRepository", "✅ Logout successful - session cleared, users preserved")

            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            android.util.Log.e("AuthRepository", "❌ Logout error", e)
            emit(Resource.Error(e.localizedMessage ?: "An error occurred during logout"))
        }
    }

    override fun getCurrentUser(): Flow<User?> = flow {
        try {
            val userId = preferencesManager.userId
            userId.collect { id ->
                if (id != null) {
                    userDao.getUserById(id).collect { userEntity ->
                        emit(userEntity?.toUser())
                    }
                } else {
                    emit(null)
                }
            }
        } catch (e: Exception) {
            emit(null)
        }
    }

    override fun isLoggedIn(): Flow<Boolean> = flow {
        preferencesManager.authToken.collect { token ->
            emit(!token.isNullOrEmpty())
        }
    }
}

