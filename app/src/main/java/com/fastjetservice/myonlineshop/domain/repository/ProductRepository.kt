package com.fastjetservice.myonlineshop.domain.repository

import com.fastjetservice.myonlineshop.domain.model.Product // Import the domain model
import com.fastjetservice.myonlineshop.domain.model.SingleProduct
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun getProducts(): Flow<List<Product>> // Use domain Product

    suspend fun refreshProducts()
    suspend fun getProductById(id: Int): SingleProduct? // Use domain Product
}
