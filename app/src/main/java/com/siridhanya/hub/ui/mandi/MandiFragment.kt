package com.siridhanya.hub.ui.mandi

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.chip.Chip
import com.siridhanya.hub.databinding.FragmentMandiBinding
import com.siridhanya.hub.ui.mandi.adapter.MandiPriceAdapter

class MandiFragment : Fragment() {

    private var _binding: FragmentMandiBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MandiViewModel by viewModels()
    private lateinit var adapter: MandiPriceAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMandiBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupFilterChips()
        observeData()
    }

    private fun setupRecyclerView() {
        adapter = MandiPriceAdapter { price ->
            val intent = Intent(requireContext(), MandiDetailActivity::class.java)
            intent.putExtra("priceId", price.id)
            startActivity(intent)
        }
        binding.rvMandiPrices.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMandiPrices.adapter = adapter
    }

    private fun setupFilterChips() {
        viewModel.milletFilters.forEach { filter ->
            val chip = Chip(requireContext()).apply {
                text = filter
                isCheckable = true
                isChecked = filter == "All"
                setOnClickListener { viewModel.filterByMillet(filter) }
            }
            binding.chipGroupFilter.addView(chip)
        }
    }

    private fun observeData() {
        viewModel.prices.observe(viewLifecycleOwner) { prices ->
            adapter.submitList(prices)
            binding.tvPriceCount.text = "${prices.size} markets"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
