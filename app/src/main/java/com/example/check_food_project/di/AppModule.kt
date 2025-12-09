package com.example.check_food_project.di

import com.example.check_food_project.data.repository.FakeProductRepository
import com.example.check_food_project.data.repository.ProductRepositoryImpl
import com.example.check_food_project.domain.repository.ProductRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideFakeProductRepository(): FakeProductRepository {
        return FakeProductRepository()
    }

    @Provides
    @Singleton
    fun provideProductRepository(
        fakeRepository: FakeProductRepository
    ): ProductRepository {
        return ProductRepositoryImpl(fakeRepository)
    }
}