package com.example.laba4.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.laba4.R
import com.example.laba4.SharedViewModel
import com.example.laba4.adapters.RecommendationAdapter
import com.example.laba4.data.DataSource
import com.example.laba4.databinding.FragmentCategoryDetailBinding

class CategoryDetailFragment : Fragment() {
    private var _binding: FragmentCategoryDetailBinding? = null
    private val binding get() = _binding!!
    private lateinit var sharedViewModel: SharedViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCategoryDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sharedViewModel = ViewModelProvider(requireActivity())[SharedViewModel::class.java]

        sharedViewModel.selectedCategoryId.observe(viewLifecycleOwner) { categoryId ->
            if (categoryId != null) {
                val category = DataSource.categories.find { it.id == categoryId }
                binding.tvCategoryTitle.text = category?.let { getString(it.nameResId) } ?: getString(R.string.category_default)

                val recommendations = DataSource.getRecommendationsForCategory(categoryId)
                binding.rvRecommendations.layoutManager = LinearLayoutManager(requireContext())
                binding.rvRecommendations.adapter = RecommendationAdapter(
                    requireContext(),
                    recommendations
                ) { recommendation ->
                    sharedViewModel.selectRecommendation(recommendation.id)
                    view.findNavController().navigate(R.id.detailFragment)
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}