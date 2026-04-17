package com.example.laba4.data

import com.example.laba4.R

object DataSource {
    val categories = listOf(
        Category(1, "Кофейни", R.drawable.ic_coffee),
        Category(2, "Рестораны", R.drawable.ic_restaurant),
        Category(3, "Парки", R.drawable.ic_park),
        Category(4, "Торговые центры", R.drawable.ic_shopping),
        Category(5, "Для детей", R.drawable.ic_kids)
    )

    val recommendations = listOf(
        Recommendation(1, "Starbucks Центральный", "Уютная атмосфера, отличный латте", R.drawable.img_coffee1, 1),
        Recommendation(2, "Coffee Bean", "Лучший эспрессо в городе", R.drawable.img_coffee2, 1),
        Recommendation(3, "Арт-кафе", "Кофе ручной обжарки, десерты", R.drawable.img_coffee3, 1),

        Recommendation(4, "Райская паста", "Настоящая итальянская кухня", R.drawable.img_rest1, 2),
        Recommendation(5, "Мастер суши", "Свежие суши и сашими", R.drawable.img_rest2, 2),
        Recommendation(6, "Бургерная №1", "Сочные бургеры с крафтовым пивом", R.drawable.img_rest3, 2),

        Recommendation(7, "Центральный парк", "Пешеходные тропы и озеро", R.drawable.img_park1, 3),
        Recommendation(8, "Ботанический сад", "Экзотические растения и цветы", R.drawable.img_park2, 3),
        Recommendation(9, "Парк у реки", "Места для пикников и детская площадка", R.drawable.img_park3, 3),

        Recommendation(10, "Мега Молл", "Более 200 магазинов и фуд-корт", R.drawable.img_shop1, 4),
        Recommendation(11, "Модный проспект", "Бутики люксовых брендов", R.drawable.img_shop2, 4),
        Recommendation(12, "Жемчужная Плаза", "Новинки гаджетов и техники", R.drawable.img_shop3, 4),

        Recommendation(13, "Детский парк приключений", "Батуты, скалодромы", R.drawable.img_kids1, 5),
        Recommendation(14, "Детский музей", "Интерактивные научные экспонаты", R.drawable.img_kids2, 5),
        Recommendation(15, "Парк альпак «Симба»", "Альпаки, кролики, козлята", R.drawable.img_kids3, 5)
    )

    fun getRecommendationsForCategory(categoryId: Int): List<Recommendation> {
        return recommendations.filter { it.categoryId == categoryId }
    }

    fun getRecommendationById(id: Int): Recommendation? {
        return recommendations.find { it.id == id }
    }
}