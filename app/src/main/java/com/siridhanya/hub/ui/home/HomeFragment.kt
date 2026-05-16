package com.siridhanya.hub.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.siridhanya.hub.R
import com.siridhanya.hub.data.repository.DataRepository
import com.siridhanya.hub.databinding.FragmentHomeBinding
import com.siridhanya.hub.ui.home.adapter.MilletCardAdapter

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupMilletCards()
        setupQuickActions()
        setupImpactStats()
    }

    private fun setupMilletCards() {
        val millets = DataRepository.getMillets()
        val adapter = MilletCardAdapter(millets) { millet ->
            // Navigate to health benefits detail
            val bundle = Bundle().apply { putInt("milletId", millet.id) }
            findNavController().navigate(R.id.action_home_to_health, bundle)
        }
        binding.rvMillets.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.rvMillets.adapter = adapter
    }

    private fun setupQuickActions() {
        binding.cardMandiWatch.setOnClickListener {
            findNavController().navigate(R.id.mandiFragment)
        }
        binding.cardRecipeLab.setOnClickListener {
            findNavController().navigate(R.id.recipeFragment)
        }
        binding.cardHealthBenefits.setOnClickListener {
            findNavController().navigate(R.id.healthFragment)
        }
        binding.cardDirectBuy.setOnClickListener {
            findNavController().navigate(R.id.directBuyFragment)
        }
    }

    private fun setupImpactStats() {
        // Animate the impact numbers
        binding.tvWaterSaving.text = "70%"
        binding.tvFarmers.text = "2.5L+"
        binding.tvDistricts.text = "30"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
