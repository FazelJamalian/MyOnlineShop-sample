package com.fastjetservice.myonlineshop.domain.use_case

import com.fastjetservice.myonlineshop.domain.model.Product
import com.fastjetservice.myonlineshop.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetProductsDataUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {
    operator fun invoke() : Flow<ArrayList<Product>> = flow {
        val data = productRepository.getProducts()
        val products =
            data?.map { product ->
                Product(
                    id = product.id,
                    image = product.image,
                    name = product.name,
                    price = product.price,
                    discount = product.discount
                )
            }?.toCollection(ArrayList()) ?: ArrayList()
        emit(products)
    }
}
