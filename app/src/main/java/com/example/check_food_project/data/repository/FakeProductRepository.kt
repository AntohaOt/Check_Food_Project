package com.example.check_food_project.data.repository

import com.example.check_food_project.data.dto.ProductDto
import kotlinx.coroutines.delay

class FakeProductRepository {

    private val fakeProducts = listOf(
        ProductDto(1, "Яблоко", 0.3, 0.2, 11.8, 52),
        ProductDto(2, "Банан", 1.1, 0.3, 22.8, 96),
        ProductDto(3, "Куриная грудка", 31.0, 3.6, 0.0, 165),
        ProductDto(4, "Рис вареный", 2.7, 0.3, 28.0, 130),
        ProductDto(5, "Творог 5%", 17.2, 5.0, 1.8, 121),
        ProductDto(6, "Яйцо куриное", 12.7, 11.5, 0.7, 157),
        ProductDto(7, "Овсянка", 13.2, 6.2, 65.7, 389),
        ProductDto(8, "Лосось", 20.0, 13.0, 0.0, 208)
    )

    suspend fun getProducts(): List<ProductDto> {
        delay(1000)
        return fakeProducts
    }

    suspend fun searchProducts(query: String): List<ProductDto> {
        delay(500)
        return fakeProducts.filter {
            it.name.contains(query, ignoreCase = true)
        }
    }
}