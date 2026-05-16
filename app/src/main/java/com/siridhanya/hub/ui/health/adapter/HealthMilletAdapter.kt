package com.siridhanya.hub.ui.health.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.siridhanya.hub.data.model.Millet
import com.siridhanya.hub.databinding.ItemHealthMilletBinding

class HealthMilletAdapter(
    private val millets: List<Millet>
) : RecyclerView.Adapter<HealthMilletAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemHealthMilletBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(millet: Millet) {
            binding.ivMilletImage.setImageResource(millet.imageRes)
            binding.tvMilletNameKannada.text = millet.nameKannada
            binding.tvMilletNameEnglish.text = millet.nameEnglish
            binding.tvDescription.text = millet.description

            // Color accent strip
            try {
                binding.viewAccent.setBackgroundColor(Color.parseColor(millet.colorHex))
            } catch (e: IllegalArgumentException) { /* ignore */ }

            // Health benefits as bullet points
            binding.tvBenefits.text = millet.healthBenefits.joinToString("\n") { "✓  $it" }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHealthMilletBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(millets[position])

    override fun getItemCount() = millets.size
}
