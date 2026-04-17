package com.example.laba4.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
data class Recommendation(
    val id: Int,
    @StringRes val nameResId: Int,
    @StringRes val descriptionResId: Int,
    @DrawableRes val imageResId: Int,
    val categoryId: Int
)