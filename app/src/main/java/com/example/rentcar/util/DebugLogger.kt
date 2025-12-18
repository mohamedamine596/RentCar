package com.example.rentcar.util

import android.util.Log

object DebugLogger {
    private const val TAG = "RentCarDebug"

    fun logLogin(email: String) {
        Log.d(TAG, "=== LOGIN ATTEMPT ===")
        Log.d(TAG, "Email: $email")
    }

    fun logLoginSuccess(userId: String, role: String) {
        Log.d(TAG, "=== LOGIN SUCCESS ===")
        Log.d(TAG, "User ID: $userId")
        Log.d(TAG, "Role: $role")
    }

    fun logLoginError(error: String) {
        Log.e(TAG, "=== LOGIN ERROR ===")
        Log.e(TAG, "Error: $error")
    }

    fun logMockDataService(action: String, details: String) {
        Log.d(TAG, "=== MOCK DATA SERVICE ===")
        Log.d(TAG, "Action: $action")
        Log.d(TAG, "Details: $details")
    }
}

