package com.siridhanya.hub.data.model

/**
 * Represents a millet price entry at a specific mandi (market)
 */
data class MandiPrice(
    val id: Int,
    val milletName: String,
    val milletNameKannada: String,
    val mandiName: String,          // e.g., Davangere, Bengaluru
    val currentPrice: Double,       // Price per quintal in INR
    val previousPrice: Double,      // Yesterday's price
    val weeklyHigh: Double,
    val weeklyLow: Double,
    val weeklyPrices: List<Double>, // Last 7 days prices
    val lastUpdated: String,
    val unit: String = "per quintal"
) {
    val priceChange: Double get() = currentPrice - previousPrice
    val isUp: Boolean get() = priceChange >= 0
    val changePercent: Double get() = if (previousPrice > 0) (priceChange / previousPrice) * 100 else 0.0
}
