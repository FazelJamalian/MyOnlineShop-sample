package com.fastjetservice.myonlineshop.domain.use_cases

import com.fastjetservice.myonlineshop.domain.model.Product
import com.fastjetservice.myonlineshop.domain.model.Resource
import com.fastjetservice.myonlineshop.domain.model.SingleProduct
import com.fastjetservice.myonlineshop.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

/**
 * این Use Case وظیفه دریافت جزئیات یک محصول خاص را بر اساس ID آن بر عهده دارد.
 * خروجی این کلاس یک Flow از نوع Resource است تا وضعیت‌های مختلف (لودینگ، موفقیت، خطا) را مدیریت کند.
 */
class GetProductDetailsUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {

    /**
     * منطق دریافت جزئیات محصول را اجرا می‌کند.
     * @param id شناسه محصول مورد نظر.
     * @return یک Flow که وضعیت عملیات را در قالب Resource منتشر می‌کند.
     */
    operator fun invoke(id: Int): Flow<Resource<SingleProduct>> = flow {
        try {
            emit(Resource.Loading())
            val product = productRepository.getProductById(id)
            if (product != null) {
                emit(Resource.Success(product))
            } else {
                emit(Resource.Error("Product not found"))
            }
        } catch (e: Exception) {
            // در اینجا می‌توان انواع مختلف خطا (شبکه، سرور و ...) را مدیریت کرد
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        }
    }
}
