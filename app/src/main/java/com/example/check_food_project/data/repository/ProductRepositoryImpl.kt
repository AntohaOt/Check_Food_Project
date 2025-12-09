package com.example.check_food_project.data.repository

import com.example.check_food_project.data.dto.ProductDto
import com.example.check_food_project.domain.model.Product
import com.example.check_food_project.domain.repository.ProductRepository

class ProductRepositoryImpl(
    private val fakeRepository: FakeProductRepository
) : ProductRepository {

    override suspend fun getProducts(): List<Product> {
        return fakeRepository.getProducts().map { it.toProduct() }
    }

    override suspend fun searchProducts(query: String): List<Product> {
        return fakeRepository.searchProducts(query).map { it.toProduct() }
    }

    private fun ProductDto.toProduct(): Product {
        return Product(
            id = id,
            name = name,
            protein = protein,
            fat = fat,
            carbs = carbs,
            calories = calories
        )
    }
}