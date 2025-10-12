package com.fastjetservice.myonlineshop.domain.use_cases

import com.fastjetservice.myonlineshop.domain.model.Product
import com.fastjetservice.myonlineshop.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * این Use Case وظیفه دریافت و فیلتر کردن محصولات بر اساس دسته‌بندی را بر عهده دارد.
 */
class GetProductsByCategoryUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {

    /**
     * با دریافت نام دسته‌بندی، جریانی از لیست محصولات مربوط به آن دسته را برمی‌گرداند.
     * @param category نام دسته‌بندی برای فیلتر کردن.
     */
    operator fun invoke(category: String): Flow<List<Product>> {
        return productRepository.getProducts().map { products ->
            if (category.equals("all", ignoreCase = true)) {
                products // اگر دسته‌بندی "all" باشد، همه محصولات را برگردان
            } else {
                products.filter { it.category.equals(category, ignoreCase = true) }
            }
        }
    }
}
