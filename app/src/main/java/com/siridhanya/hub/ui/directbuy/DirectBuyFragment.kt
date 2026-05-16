package com.siridhanya.hub.ui.directbuy

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.siridhanya.hub.data.repository.DataRepository
import com.siridhanya.hub.databinding.FragmentDirectBuyBinding
import com.siridhanya.hub.ui.directbuy.adapter.FpoAdapter

class DirectBuyFragment : Fragment() {

    private var _binding: FragmentDirectBuyBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDirectBuyBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val fpoList = DataRepository.getFpoContacts()
        val adapter = FpoAdapter(fpoList) { fpo ->
            // Simulate call intent
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${fpo.phone}"))
            startActivity(intent)
        }
        binding.rvFpo.layoutManager = LinearLayoutManager(requireContext())
        binding.rvFpo.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
