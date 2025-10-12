package com.fastjetservice.myonlineshop.data.repository

import com.fastjetservice.myonlineshop.data.local.db.dao.ProductDao
import com.fastjetservice.myonlineshop.data.mapper.toProduct
import com.fastjetservice.myonlineshop.data.mapper.toProductEntity
import com.fastjetservice.myonlineshop.data.remote.api.ApiService
import com.fastjetservice.myonlineshop.domain.model.Product
import com.fastjetservice.myonlineshop.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val api: ApiService,
    private val productDao: ProductDao
) : ProductRepository {

    override fun getProducts(): Flow<List<Product>> { // Use domain Product
        return productDao.getProducts().map { entities ->
            entities.map { it.toProduct() } // Use toDomainProduct()
        }
    }

    override suspend fun refreshProducts() {
        try {
            val productDto = api.getProductsApi()
            productDao.insertProducts(productDto.map { it.toProductEntity() })
        } catch (e: Exception) {
            // Replace NetworkException with IOException
            throw IOException("Failed to fetch products", e)
        }
    }

    override fun getProductById(id: Long): Product? { // Use domain Product
        return productDao.getProductById(id)?.toProduct() // Use toDomainProduct()
    }
}


