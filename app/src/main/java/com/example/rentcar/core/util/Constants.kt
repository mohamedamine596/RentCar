package com.example.rentcar.core.util

object Constants {
    // API
    const val BASE_URL = "https://api.rentcar.example.com/"
    const val CONNECT_TIMEOUT = 30L
    const val READ_TIMEOUT = 30L
    const val WRITE_TIMEOUT = 30L

    // DataStore Keys
    const val DATASTORE_NAME = "rentcar_preferences"
    const val KEY_AUTH_TOKEN = "auth_token"
    const val KEY_USER_ID = "user_id"
    const val KEY_USER_ROLE = "user_role"
    const val KEY_ONBOARDING_COMPLETED = "onboarding_completed"

    // User Roles
    const val ROLE_CUSTOMER = "CUSTOMER"
    const val ROLE_STAFF = "STAFF"
    const val ROLE_ADMIN = "ADMIN"

    // Vehicle Categories
    const val CATEGORY_ECONOMY = "Economy"
    const val CATEGORY_COMPACT = "Compact"
    const val CATEGORY_SEDAN = "Sedan"
    const val CATEGORY_SUV = "SUV"
    const val CATEGORY_LUXURY = "Luxury"
    const val CATEGORY_SPORTS = "Sports"

    // Booking Status
    const val STATUS_PENDING = "PENDING"
    const val STATUS_CONFIRMED = "CONFIRMED"
    const val STATUS_ACTIVE = "ACTIVE"
    const val STATUS_COMPLETED = "COMPLETED"
    const val STATUS_CANCELLED = "CANCELLED"

    // Payment Status
    const val PAYMENT_PENDING = "PENDING"
    const val PAYMENT_SUCCESS = "SUCCESS"
    const val PAYMENT_FAILED = "FAILED"

    // Vehicle Status
    const val VEHICLE_AVAILABLE = "AVAILABLE"
    const val VEHICLE_RENTED = "RENTED"
    const val VEHICLE_MAINTENANCE = "MAINTENANCE"

    // Date Format
    const val DATE_FORMAT = "yyyy-MM-dd"
    const val DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss"
    const val DISPLAY_DATE_FORMAT = "dd MMM yyyy"

    // Pricing
    const val INSURANCE_DAILY_RATE = 15.0
    const val TAX_PERCENTAGE = 0.08

    // Pagination
    const val PAGE_SIZE = 20
}

