package com.siridhanya.hub.ui.health

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.siridhanya.hub.data.repository.DataRepository
import com.siridhanya.hub.databinding.FragmentHealthBinding
import com.siridhanya.hub.ui.health.adapter.HealthMilletAdapter

class HealthFragment : Fragment() {

    private var _binding: FragmentHealthBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHealthBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val millets = DataRepository.getMillets()
        val adapter = HealthMilletAdapter(millets)
        binding.rvHealthMillets.layoutManager = LinearLayoutManager(requireContext())
        binding.rvHealthMillets.adapter = adapter

        // Handle deep-link from HomeFragment
        val milletId = arguments?.getInt("milletId", -1) ?: -1
        if (milletId != -1) {
            val index = millets.indexOfFirst { it.id == milletId }
            if (index >= 0) binding.rvHealthMillets.scrollToPosition(index)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
