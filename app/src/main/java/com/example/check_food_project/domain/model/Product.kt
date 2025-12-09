package com.example.check_food_project.domain.model

data class Product(
    val id: Int,
    val name: String,
    val protein: Double,
    val fat: Double,
    val carbs: Double,
    val calories: Int
) {
    val bjuString: String
        get() = "Б: ${protein}г, Ж: ${fat}г, У: ${carbs}г"
}