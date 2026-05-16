package com.siridhanya.hub.ui.recipe.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.siridhanya.hub.R
import com.siridhanya.hub.data.model.Recipe
import com.siridhanya.hub.databinding.ItemRecipeCardBinding

class RecipeAdapter(
    private val onRecipeClick: (Recipe) -> Unit,
    private val onSaveClick: (Recipe) -> Unit
) : ListAdapter<Recipe, RecipeAdapter.ViewHolder>(DiffCallback()) {

    private var savedIds: Set<Int> = emptySet()

    fun updateSavedIds(ids: Set<Int>) {
        savedIds = ids
        notifyDataSetChanged()
    }

    inner class ViewHolder(private val binding: ItemRecipeCardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(recipe: Recipe) {
            binding.tvRecipeNameKannada.text = recipe.nameKannada
            binding.tvRecipeNameEnglish.text = recipe.nameEnglish
            binding.tvMilletType.text = recipe.milletTypeKannada
            binding.tvPrepTime.text = "${recipe.prepTimeMinutes + recipe.cookTimeMinutes} min"
            binding.tvDifficulty.text = recipe.difficulty.name
            binding.ivRecipeImage.setImageResource(recipe.imageRes)

            // Health tags (show first 2)
            binding.tvHealthTag1.text = recipe.healthTags.getOrNull(0) ?: ""
            binding.tvHealthTag2.text = recipe.healthTags.getOrNull(1) ?: ""

            // Save button state
            val isSaved = savedIds.contains(recipe.id)
            binding.btnSave.setImageResource(
                if (isSaved) R.drawable.ic_bookmark_filled else R.drawable.ic_bookmark_outline
            )

            binding.root.setOnClickListener { onRecipeClick(recipe) }
            binding.btnSave.setOnClickListener { onSaveClick(recipe) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemRecipeCardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<Recipe>() {
        override fun areItemsTheSame(oldItem: Recipe, newItem: Recipe) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Recipe, newItem: Recipe) = oldItem == newItem
    }
}
