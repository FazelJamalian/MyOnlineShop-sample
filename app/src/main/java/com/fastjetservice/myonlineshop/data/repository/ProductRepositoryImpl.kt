package com.fastjetservice.myonlineshop.data.repository

import com.fastjetservice.myonlineshop.data.local.db.dao.ProductDao
import com.fastjetservice.myonlineshop.data.remote.api.ApiService
import com.fastjetservice.myonlineshop.domain.model.Product
import com.fastjetservice.myonlineshop.domain.model.SingleProduct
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
            entities.map { it.toDomain() } // Use toDomainProduct()
        }
    }

    override suspend fun refreshProducts() {
        try {
            val productDto = api.getProductsApi()
            productDao.insertProducts(productDto.map { it.toEntity() })
        } catch (e: Exception) {
            // Replace NetworkException with IOException
            throw IOException("Failed to fetch products", e)
        }
    }

    override suspend fun getProductById(id: Int): SingleProduct? { // Use domain Product
        val productDto = api.getProductByIdApi(id)
        return productDto.toDomain()
    }
}


