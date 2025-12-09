package com.example.check_food_project.domain.usecase

import com.example.check_food_project.domain.model.Product
import com.example.check_food_project.domain.repository.ProductRepository

class SearchProductsUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(query: String): List<Product> {
        if (query.isBlank()) return repository.getProducts()
        return repository.searchProducts(query)
    }
}