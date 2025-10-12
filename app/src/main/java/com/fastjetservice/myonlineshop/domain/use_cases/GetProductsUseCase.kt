package com.fastjetservice.myonlineshop.domain.use_cases

import com.fastjetservice.myonlineshop.domain.model.Product
import com.fastjetservice.myonlineshop.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * این Use Case وظیفه دریافت جریان (Flow) لیست محصولات را از ریپازیتوری بر عهده دارد.
 * استفاده از Use Case به جداسازی منطق کسب‌وکار از ViewModel کمک می‌کند.
 */
class GetProductsUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {

    /**
     * با استفاده از `operator fun invoke`، می‌توان این کلاس را مانند یک تابع فراخوانی کرد.
     * مثال: `getProductsUseCase()`
     */
    operator fun invoke(): Flow<List<Product>> {
        return productRepository.getProducts()
    }
}
