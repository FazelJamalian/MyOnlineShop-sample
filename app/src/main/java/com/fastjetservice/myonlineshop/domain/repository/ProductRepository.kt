package com.fastjetservice.myonlineshop.domain.repository

import com.fastjetservice.myonlineshop.data.remote.dto.response.CategoriesResponse
import com.fastjetservice.myonlineshop.data.remote.dto.response.ProductsResponse
import com.fastjetservice.myonlineshop.domain.model.SingleProduct

interface ProductRepository {

    suspend fun getCategories(): ArrayList<CategoriesResponse> // Use domain Category
    suspend fun getProducts(): ArrayList<ProductsResponse> // Use domain Product
    suspend fun getProductById(id: Int): SingleProduct // Use domain Product
}
