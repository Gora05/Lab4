package com.example.laba4

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SharedViewModel : ViewModel() {
    private val _selectedCategoryId = MutableLiveData<Int>()
    val selectedCategoryId: LiveData<Int> = _selectedCategoryId
    private val _selectedRecommendationId = MutableLiveData<Int>()
    val selectedRecommendationId: LiveData<Int> = _selectedRecommendationId
    fun selectCategory(categoryId: Int) {
        _selectedCategoryId.value = categoryId
    }
    fun selectRecommendation(recommendationId: Int) {
        _selectedRecommendationId.value = recommendationId
    }
    fun clearCategory() {
        _selectedCategoryId.value = null
    }

    fun clearRecommendation() {
        _selectedRecommendationId.value = null
    }
}