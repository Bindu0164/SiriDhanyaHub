package com.siridhanya.hub.ui.mandi.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.siridhanya.hub.R
import com.siridhanya.hub.data.model.MandiPrice
import com.siridhanya.hub.databinding.ItemMandiPriceBinding
import java.util.Locale
import kotlin.math.abs

class MandiPriceAdapter(
    private val onClick: (MandiPrice) -> Unit
) : ListAdapter<MandiPrice, MandiPriceAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemMandiPriceBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(price: MandiPrice) {
            binding.tvMilletName.text = price.milletName
            binding.tvMilletNameKannada.text = price.milletNameKannada
            binding.tvMandiName.text = price.mandiName
            binding.tvCurrentPrice.text = "₹${String.format(Locale.getDefault(), "%.0f", price.currentPrice)}"
            binding.tvUnit.text = price.unit
            binding.tvLastUpdated.text = price.lastUpdated

            // Price trend indicator
            val changeText = if (price.isUp) {
                "▲ ₹${String.format(Locale.getDefault(), "%.0f", abs(price.priceChange))} " +
                        "(${String.format(Locale.getDefault(), "%.1f", abs(price.changePercent))}%)"
            } else {
                "▼ ₹${String.format(Locale.getDefault(), "%.0f", abs(price.priceChange))} " +
                        "(${String.format(Locale.getDefault(), "%.1f", abs(price.changePercent))}%)"
            }
            binding.tvPriceChange.text = changeText
            binding.tvPriceChange.setTextColor(
                if (price.isUp) Color.parseColor("#2E7D32") else Color.parseColor("#C62828")
            )

            // Weekly high/low
            binding.tvWeeklyHigh.text = "H: ₹${String.format(Locale.getDefault(), "%.0f", price.weeklyHigh)}"
            binding.tvWeeklyLow.text = "L: ₹${String.format(Locale.getDefault(), "%.0f", price.weeklyLow)}"

            // Trend icon
            binding.ivTrend.setImageResource(
                if (price.isUp) R.drawable.ic_trend_up else R.drawable.ic_trend_down
            )

            binding.root.setOnClickListener { onClick(price) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMandiPriceBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<MandiPrice>() {
        override fun areItemsTheSame(oldItem: MandiPrice, newItem: MandiPrice) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: MandiPrice, newItem: MandiPrice) =
            oldItem == newItem
    }
}
