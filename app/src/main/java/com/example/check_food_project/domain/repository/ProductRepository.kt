package com.example.check_food_project.domain.repository

import com.example.check_food_project.domain.model.Product

interface ProductRepository {
    suspend fun getProducts(): List<Product>
    suspend fun searchProducts(query: String): List<Product>
}