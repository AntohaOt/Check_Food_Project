package com.example.check_food_project.ui.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.check_food_project.data.repository.FakeProductRepository
import com.example.check_food_project.data.repository.ProductRepositoryImpl
import com.example.check_food_project.domain.usecase.GetProductsUseCase
import com.example.check_food_project.domain.usecase.SearchProductsUseCase

class ProductViewModelFactory : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProductViewModel::class.java)) {
            val fakeRepository = FakeProductRepository()
            val repository = ProductRepositoryImpl(fakeRepository)
            val getProductsUseCase = GetProductsUseCase(repository)
            val searchProductsUseCase = SearchProductsUseCase(repository)

            return ProductViewModel(getProductsUseCase, searchProductsUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}