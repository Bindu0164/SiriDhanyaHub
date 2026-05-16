package com.siridhanya.hub.data.model

/**
 * Represents a millet type (e.g., Navane, Sajje, Baragu)
 */
data class Millet(
    val id: Int,
    val nameKannada: String,       // Kannada name
    val nameEnglish: String,       // English name
    val description: String,
    val healthBenefits: List<String>,
    val imageRes: Int,
    val colorHex: String           // Earthy accent color for UI
)
