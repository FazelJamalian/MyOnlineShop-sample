package com.fastjetservice.myonlineshop.domain.repository

import com.fastjetservice.myonlineshop.domain.model.Product // Import the domain model
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun getProducts(): Flow<List<Product>> // Use domain Product

    suspend fun refreshProducts()
    fun getProductById(id: Long): Product? // Use domain Product
}
