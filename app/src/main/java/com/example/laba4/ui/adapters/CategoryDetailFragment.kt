package com.example.laba4.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.laba4.R
import com.example.laba4.adapters.RecommendationAdapter
import com.example.laba4.data.DataSource
import com.example.laba4.databinding.FragmentCategoryDetailBinding
import androidx.navigation.findNavController
class CategoryDetailFragment : Fragment() {
    private var _binding: FragmentCategoryDetailBinding? = null
    private val binding get() = _binding!!
    private val args: CategoryDetailFragmentArgs by navArgs()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCategoryDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val categoryId = args.categoryId
        val category = DataSource.categories.find { it.id == categoryId }
        binding.tvCategoryTitle.text = category?.name ?: "Категория"

        val recommendations = DataSource.getRecommendationsForCategory(categoryId)
        binding.rvRecommendations.layoutManager = LinearLayoutManager(requireContext())
        binding.rvRecommendations.adapter = RecommendationAdapter(recommendations) { recommendation ->
            val action = CategoryDetailFragmentDirections.actionCategoryDetailFragmentToDetailFragment(recommendation.id)
            view.findNavController().navigate(action)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}