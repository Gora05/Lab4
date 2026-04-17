package com.example.laba4.data

import com.example.laba4.R

object DataSource {
    val categories = listOf(
        Category(1, R.string.category_coffee, R.drawable.ic_coffee),
        Category(2, R.string.category_restaurants, R.drawable.ic_restaurant),
        Category(3, R.string.category_parks, R.drawable.ic_park),
        Category(4, R.string.category_shopping, R.drawable.ic_shopping),
        Category(5, R.string.category_kids, R.drawable.ic_kids)
    )

    val recommendations = listOf(
        Recommendation(1, R.string.coffee_starbucks, R.string.coffee_starbucks_desc, R.drawable.img_coffee1, 1),
        Recommendation(2, R.string.coffee_bean, R.string.coffee_bean_desc, R.drawable.img_coffee2, 1),
        Recommendation(3, R.string.coffee_art, R.string.coffee_art_desc, R.drawable.img_coffee3, 1),
        Recommendation(16, R.string.coffee_comfort, R.string.coffee_comfort_desc, R.drawable.img_coffee4, 1),

        Recommendation(4, R.string.rest_pasta, R.string.rest_pasta_desc, R.drawable.img_rest1, 2),
        Recommendation(5, R.string.rest_sushi, R.string.rest_sushi_desc, R.drawable.img_rest2, 2),
        Recommendation(6, R.string.rest_burger, R.string.rest_burger_desc, R.drawable.img_rest3, 2),
        Recommendation(18, R.string.rest_georgian, R.string.rest_georgian_desc, R.drawable.img_rest4, 2),

        Recommendation(7, R.string.park_central, R.string.park_central_desc, R.drawable.img_park1, 3),
        Recommendation(8, R.string.park_botanical, R.string.park_botanical_desc, R.drawable.img_park2, 3),
        Recommendation(9, R.string.park_river, R.string.park_river_desc, R.drawable.img_park3, 3),
        Recommendation(19, R.string.park_pine, R.string.park_pine, R.drawable.img_park4, 3),

        Recommendation(10, R.string.shop_mega, R.string.shop_mega_desc, R.drawable.img_shop1, 4),
        Recommendation(11, R.string.shop_fashion, R.string.shop_fashion_desc, R.drawable.img_shop2, 4),
        Recommendation(12, R.string.shop_elec, R.string.shop_elec_desc, R.drawable.img_shop3, 4),
        Recommendation(20, R.string.shop_outlet, R.string.shop_outlet_desc, R.drawable.img_shop4, 4),

        Recommendation(13, R.string.kids_adventure, R.string.kids_adventure_desc, R.drawable.img_kids1, 5),
        Recommendation(14, R.string.kids_museum, R.string.kids_museum_desc, R.drawable.img_kids2, 5),
        Recommendation(15, R.string.kids_zoo, R.string.kids_zoo_desc, R.drawable.img_kids3, 5),
        Recommendation(21, R.string.kids_kidzania, R.string.kids_kidzania_desc, R.drawable.img_kids4, 5),

        )

    fun getRecommendationsForCategory(categoryId: Int): List<Recommendation> {
        return recommendations.filter { it.categoryId == categoryId }
    }

    fun getRecommendationById(id: Int): Recommendation? {
        return recommendations.find { it.id == id }
    }
}