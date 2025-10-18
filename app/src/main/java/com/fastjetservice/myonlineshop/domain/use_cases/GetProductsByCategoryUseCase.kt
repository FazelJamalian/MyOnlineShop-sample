package com.fastjetservice.myonlineshop.domain.use_cases

import com.fastjetservice.myonlineshop.domain.model.Product
import com.fastjetservice.myonlineshop.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * این Use Case وظیفه دریافت و فیلتر کردن محصولات بر اساس دسته‌بندی را بر عهده دارد.
 */
class SearchProductsByNameUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {

    /**
     * با دریافت نام دسته‌بندی، جریانی از لیست محصولات مربوط به آن دسته را برمی‌گرداند.
     * @param query نام  برای فیلتر کردن.
     */
    operator fun invoke(query: String): Flow<List<Product>> {
        return productRepository.getProducts().map { products ->
            if (query.equals("", ignoreCase = true)) {
                products // همه محصولات را برگردان
            } else {
                products.filter { it.name.contains(query, ignoreCase = true) }
            }
        }
    }
}
