package com.siridhanya.hub.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity for persisting saved/favourite recipes
 */
@Entity(tableName = "saved_recipes")
data class SavedRecipeEntity(
    @PrimaryKey val recipeId: Int,
    val nameEnglish: String,
    val nameKannada: String,
    val milletType: String,
    val savedAt: Long = System.currentTimeMillis()
)
