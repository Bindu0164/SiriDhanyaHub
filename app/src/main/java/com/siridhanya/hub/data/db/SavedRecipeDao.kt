package com.siridhanya.hub.data.db

import androidx.lifecycle.LiveData
import androidx.room.*

/**
 * DAO for saved recipe CRUD operations
 */
@Dao
interface SavedRecipeDao {

    @Query("SELECT * FROM saved_recipes ORDER BY savedAt DESC")
    fun getAllSaved(): LiveData<List<SavedRecipeEntity>>

    @Query("SELECT recipeId FROM saved_recipes")
    suspend fun getAllSavedIds(): List<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(recipe: SavedRecipeEntity)

    @Query("DELETE FROM saved_recipes WHERE recipeId = :id")
    suspend fun unsave(id: Int)

    @Query("SELECT COUNT(*) FROM saved_recipes WHERE recipeId = :id")
    suspend fun isSaved(id: Int): Int
}
