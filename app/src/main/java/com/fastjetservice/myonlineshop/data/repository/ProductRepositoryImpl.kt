package com.fastjetservice.myonlineshop.data.repository

import com.fastjetservice.myonlineshop.data.mapper.toDomain
import com.fastjetservice.myonlineshop.data.remote.api.ApiService
import com.fastjetservice.myonlineshop.data.remote.dto.response.CategoriesResponse
import com.fastjetservice.myonlineshop.data.remote.dto.response.ProductsResponse
import com.fastjetservice.myonlineshop.domain.model.SingleProduct
import com.fastjetservice.myonlineshop.domain.repository.ProductRepository
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val api: ApiService,
) : ProductRepository {

    override suspend fun getCategories(): ArrayList<CategoriesResponse> {
        val response = api.getCategoriesApi()
        return response
    }

    override suspend fun getProducts(): ArrayList<ProductsResponse> {
        val response = api.getProductsApi()
        return response
    }

    override suspend fun getProductById(id: Int): SingleProduct {
        val response = api.getProductByIdApi(id)
        return response.toDomain()
    }
}





