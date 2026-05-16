package com.siridhanya.hub.ui.recipe

import android.app.Application
import androidx.lifecycle.*
import com.siridhanya.hub.data.db.AppDatabase
import com.siridhanya.hub.data.db.SavedRecipeEntity
import com.siridhanya.hub.data.model.Recipe
import com.siridhanya.hub.data.repository.DataRepository
import kotlinx.coroutines.launch

class RecipeViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getInstance(application).savedRecipeDao()
    private val allRecipes = DataRepository.getRecipes()

    private val _recipes = MutableLiveData<List<Recipe>>(allRecipes)
    val recipes: LiveData<List<Recipe>> = _recipes

    private val _searchQuery = MutableLiveData<String>("")
    val searchQuery: LiveData<String> = _searchQuery

    private val _selectedMillet = MutableLiveData<String>("All")
    val selectedMillet: LiveData<String> = _selectedMillet

    val savedRecipes: LiveData<List<SavedRecipeEntity>> = dao.getAllSaved()

    val milletFilters = listOf("All", "Navane", "Sajje", "Baragu", "Ragi")

    fun search(query: String) {
        _searchQuery.value = query
        applyFilters()
    }

    fun filterByMillet(millet: String) {
        _selectedMillet.value = millet
        applyFilters()
    }

    private fun applyFilters() {
        val query = _searchQuery.value.orEmpty()
        val millet = _selectedMillet.value ?: "All"

        _recipes.value = allRecipes.filter { recipe ->
            val matchesMillet = millet == "All" || recipe.milletType.equals(millet, ignoreCase = true)
            val matchesQuery = query.isEmpty() ||
                    recipe.nameEnglish.contains(query, ignoreCase = true) ||
                    recipe.nameKannada.contains(query, ignoreCase = true) ||
                    recipe.milletType.contains(query, ignoreCase = true)
            matchesMillet && matchesQuery
        }
    }

    fun toggleSave(recipe: Recipe) {
        viewModelScope.launch {
            val saved = dao.isSaved(recipe.id) > 0
            if (saved) {
                dao.unsave(recipe.id)
            } else {
                dao.save(
                    SavedRecipeEntity(
                        recipeId = recipe.id,
                        nameEnglish = recipe.nameEnglish,
                        nameKannada = recipe.nameKannada,
                        milletType = recipe.milletType
                    )
                )
            }
        }
    }

    fun getRecipeById(id: Int): Recipe? = allRecipes.find { it.id == id }
}
