package com.siridhanya.hub.ui.recipe.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.siridhanya.hub.databinding.ItemRecipeStepBinding

class StepAdapter(
    private val stepsKannada: List<String>,
    private val stepsEnglish: List<String>
) : RecyclerView.Adapter<StepAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemRecipeStepBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(position: Int) {
            binding.tvStepNumber.text = "Step ${position + 1}"
            binding.tvStepKannada.text = stepsKannada.getOrNull(position) ?: ""
            binding.tvStepEnglish.text = stepsEnglish.getOrNull(position) ?: ""
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemRecipeStepBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(position)

    override fun getItemCount() = stepsKannada.size
}
