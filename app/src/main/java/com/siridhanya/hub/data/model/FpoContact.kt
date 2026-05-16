package com.siridhanya.hub.data.model

/**
 * Farmer Producer Organization contact for Direct Buy feature
 */
data class FpoContact(
    val id: Int,
    val name: String,
    val location: String,
    val district: String,
    val phone: String,
    val millets: List<String>,      // Millets they deal in
    val minOrderKg: Int,
    val pricePerKg: Double,
    val rating: Float,
    val isVerified: Boolean = true
)
