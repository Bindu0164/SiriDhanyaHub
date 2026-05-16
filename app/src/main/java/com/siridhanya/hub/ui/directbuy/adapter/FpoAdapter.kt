package com.siridhanya.hub.ui.directbuy.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.siridhanya.hub.data.model.FpoContact
import com.siridhanya.hub.databinding.ItemFpoContactBinding
import java.util.Locale

class FpoAdapter(
    private val fpoList: List<FpoContact>,
    private val onCallClick: (FpoContact) -> Unit
) : RecyclerView.Adapter<FpoAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemFpoContactBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(fpo: FpoContact) {
            binding.tvFpoName.text = fpo.name
            binding.tvLocation.text = "${fpo.location}, ${fpo.district}"
            binding.tvPhone.text = fpo.phone
            binding.tvMillets.text = fpo.millets.joinToString(" • ")
            binding.tvMinOrder.text = "Min order: ${fpo.minOrderKg} kg"
            binding.tvPrice.text = "₹${String.format(Locale.getDefault(), "%.1f", fpo.pricePerKg)}/kg"
            binding.ratingBar.rating = fpo.rating
            binding.tvRating.text = String.format(Locale.getDefault(), "%.1f", fpo.rating)

            if (fpo.isVerified) {
                binding.tvVerified.visibility = android.view.View.VISIBLE
            } else {
                binding.tvVerified.visibility = android.view.View.GONE
            }

            binding.btnCall.setOnClickListener { onCallClick(fpo) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFpoContactBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(fpoList[position])

    override fun getItemCount() = fpoList.size
}
