package com.siridhanya.hub.ui.mandi

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.siridhanya.hub.databinding.ActivityMandiDetailBinding
import java.util.Locale
import kotlin.math.abs

class MandiDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMandiDetailBinding
    private lateinit var viewModel: MandiViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMandiDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[MandiViewModel::class.java]

        val priceId = intent.getIntExtra("priceId", -1)
        val price = viewModel.getPriceById(priceId) ?: run { finish(); return }

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "${price.milletName} - ${price.mandiName}"

        binding.tvMilletNameKannada.text = price.milletNameKannada
        binding.tvMilletNameEnglish.text = price.milletName
        binding.tvMandiName.text = price.mandiName
        binding.tvCurrentPrice.text = "₹${String.format(Locale.getDefault(), "%.0f", price.currentPrice)}"
        binding.tvUnit.text = price.unit
        binding.tvLastUpdated.text = "Last updated: ${price.lastUpdated}"

        val changeText = if (price.isUp) {
            "▲ ₹${String.format(Locale.getDefault(), "%.0f", abs(price.priceChange))} today"
        } else {
            "▼ ₹${String.format(Locale.getDefault(), "%.0f", abs(price.priceChange))} today"
        }
        binding.tvPriceChange.text = changeText
        binding.tvPriceChange.setTextColor(
            if (price.isUp) Color.parseColor("#2E7D32") else Color.parseColor("#C62828")
        )

        binding.tvWeeklyHigh.text = "₹${String.format(Locale.getDefault(), "%.0f", price.weeklyHigh)}"
        binding.tvWeeklyLow.text = "₹${String.format(Locale.getDefault(), "%.0f", price.weeklyLow)}"

        // Draw simple 7-day price chart using the custom view
        binding.priceChartView.setPrices(price.weeklyPrices)
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
