package com.siridhanya.hub.data.model

/**
 * Represents a millet-based recipe with Kannada instructions
 */
data class Recipe(
    val id: Int,
    val nameKannada: String,
    val nameEnglish: String,
    val milletType: String,         // e.g., "Navane", "Sajje", "Baragu"
    val milletTypeKannada: String,
    val description: String,
    val prepTimeMinutes: Int,
    val cookTimeMinutes: Int,
    val servings: Int,
    val difficulty: Difficulty,
    val ingredients: List<String>,
    val stepsKannada: List<String>,
    val stepsEnglish: List<String>,
    val healthTags: List<String>,   // e.g., "Diabetic Friendly", "High Protein"
    val imageRes: Int,
    var isSaved: Boolean = false
) {
    enum class Difficulty { EASY, MEDIUM, HARD }
}
