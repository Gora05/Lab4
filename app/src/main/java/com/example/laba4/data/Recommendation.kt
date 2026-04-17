package com.example.laba4.data

import androidx.annotation.DrawableRes

data class Recommendation(
    val id: Int,
    val name: String,
    val description: String,
    @DrawableRes val imageResId: Int,
    val categoryId: Int
)
