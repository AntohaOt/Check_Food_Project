package com.example.check_food_project.data.dto

data class ProductDto(
    val id: Int,
    val name: String,
    val protein: Double,
    val fat: Double,
    val carbs: Double,
    val calories: Int
)