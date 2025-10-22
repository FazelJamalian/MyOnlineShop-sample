package com.fastjetservice.myonlineshop.domain.use_case

import com.fastjetservice.myonlineshop.domain.model.Category
import com.fastjetservice.myonlineshop.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetCategoriesDataUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {
    operator fun invoke(): Flow<ArrayList<Category>> = flow {
        val data = productRepository.getCategories()
        val categories =
            data?.map { category ->
                Category(
                    id = category.id,
                    image = category.image,
                    name = category.name,
                )
            }?.toCollection(ArrayList()) ?: ArrayList()
        emit(categories)
    }
}