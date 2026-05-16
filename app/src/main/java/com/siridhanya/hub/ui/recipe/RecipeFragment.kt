package com.siridhanya.hub.ui.recipe

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.google.android.material.chip.Chip
import com.siridhanya.hub.databinding.FragmentRecipeBinding
import com.siridhanya.hub.ui.recipe.adapter.RecipeAdapter

class RecipeFragment : Fragment() {

    private var _binding: FragmentRecipeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: RecipeViewModel by viewModels()
    private lateinit var adapter: RecipeAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRecipeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupSearch()
        setupFilterChips()
        observeData()
    }

    private fun setupRecyclerView() {
        adapter = RecipeAdapter(
            onRecipeClick = { recipe ->
                val intent = Intent(requireContext(), RecipeDetailActivity::class.java)
                intent.putExtra("recipeId", recipe.id)
                startActivity(intent)
            },
            onSaveClick = { recipe ->
                viewModel.toggleSave(recipe)
            }
        )
        binding.rvRecipes.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvRecipes.adapter = adapter
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener { text ->
            viewModel.search(text.toString())
        }
    }

    private fun setupFilterChips() {
        viewModel.milletFilters.forEach { filter ->
            val chip = Chip(requireContext()).apply {
                text = filter
                isCheckable = true
                isChecked = filter == "All"
                setOnClickListener { viewModel.filterByMillet(filter) }
            }
            binding.chipGroupMillet.addView(chip)
        }
    }

    private fun observeData() {
        viewModel.recipes.observe(viewLifecycleOwner) { recipes ->
            adapter.submitList(recipes)
            binding.tvRecipeCount.text = "${recipes.size} recipes"
        }

        // Update saved state in adapter
        viewModel.savedRecipes.observe(viewLifecycleOwner) { savedList ->
            val savedIds = savedList.map { it.recipeId }.toSet()
            adapter.updateSavedIds(savedIds)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
