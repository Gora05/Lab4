package com.example.laba4.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.laba4.R
import com.example.laba4.SharedViewModel
import com.example.laba4.data.DataSource
import com.example.laba4.databinding.FragmentDetailBinding

class DetailFragment : Fragment() {
    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!
    private lateinit var sharedViewModel: SharedViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sharedViewModel = ViewModelProvider(requireActivity())[SharedViewModel::class.java]

        sharedViewModel.selectedRecommendationId.observe(viewLifecycleOwner) { recommendationId ->
            if (recommendationId != null) {
                val recommendation = DataSource.getRecommendationById(recommendationId)
                if (recommendation != null) {
                    binding.tvDetailTitle.text = getString(recommendation.nameResId)
                    binding.tvDetailDescription.text = getString(recommendation.descriptionResId)
                    binding.ivDetailImage.setImageResource(recommendation.imageResId)
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}