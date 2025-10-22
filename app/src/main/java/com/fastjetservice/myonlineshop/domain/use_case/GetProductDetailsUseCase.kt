package com.fastjetservice.myonlineshop.domain.use_case

import com.fastjetservice.myonlineshop.domain.model.SingleProduct
import com.fastjetservice.myonlineshop.domain.repository.ProductRepository
import javax.inject.Inject

class GetProductDetailsUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {
    suspend operator fun invoke(productId: Int): SingleProduct{
        return productRepository.getProductById(id = productId)

    }
}