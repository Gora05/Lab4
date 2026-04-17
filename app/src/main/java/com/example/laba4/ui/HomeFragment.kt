package com.example.laba4.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.laba4.R
import com.example.laba4.adapters.RecommendationAdapter
import com.example.laba4.data.DataSource
import com.example.laba4.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.tvWelcome.text = getString(R.string.welcome)
        binding.tvPopular.text = getString(R.string.popular)

        val popularRecommendations = DataSource.recommendations.take(5)
        binding.rvPopularRecommendations.layoutManager = LinearLayoutManager(requireContext())
        binding.rvPopularRecommendations.adapter = RecommendationAdapter(popularRecommendations) { recommendation ->
            val action = HomeFragmentDirections.actionHomeFragmentToDetailFragment(recommendation.id)
            view.findNavController().navigate(action)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}