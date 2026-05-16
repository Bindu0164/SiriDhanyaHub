package com.siridhanya.hub.ui.home.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.siridhanya.hub.data.model.Millet
import com.siridhanya.hub.databinding.ItemMilletCardBinding

class MilletCardAdapter(
    private val millets: List<Millet>,
    private val onClick: (Millet) -> Unit
) : RecyclerView.Adapter<MilletCardAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemMilletCardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(millet: Millet) {
            binding.tvMilletNameKannada.text = millet.nameKannada
            binding.tvMilletNameEnglish.text = millet.nameEnglish
            binding.ivMilletIcon.setImageResource(millet.imageRes)

            // Apply earthy accent color
            try {
                binding.cardMillet.setCardBackgroundColor(Color.parseColor(millet.colorHex))
            } catch (e: IllegalArgumentException) {
                // fallback color
            }

            binding.root.setOnClickListener { onClick(millet) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMilletCardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(millets[position])
    }

    override fun getItemCount() = millets.size
}
