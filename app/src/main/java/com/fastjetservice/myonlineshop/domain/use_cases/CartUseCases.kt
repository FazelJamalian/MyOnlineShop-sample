package com.fastjetservice.myonlineshop.domain.use_cases

import com.fastjetservice.myonlineshop.domain.model.CartItem
import com.fastjetservice.myonlineshop.domain.repository.ProductRepository
import javax.inject.Inject


/**
 * مدل داده برای نگهداری خلاصه محاسبات سبد خرید.
 */
data class CartSummary(
    val totalOriginalPrice: Double, // جمع کل قیمت‌ها بدون تخفیف
    val totalDiscountAmount: Double, // مجموع مبلغ تخفیف
    val finalPrice: Double           // مبلغ نهایی قابل پرداخت
)

/**
 * این Use Case وظیفه محاسبه خلاصه‌ای از سبد خرید را بر عهده دارد.
 */
class CalculateCartSummaryUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {

    /**
     * با دریافت لیستی از آیتم‌های سبد خرید، محاسبات را انجام داده و نتیجه را برمی‌گرداند.
     * @param cartItems لیستی از آیتم‌های موجود در سبد خرید.
     */
    suspend operator fun invoke(cartItems: List<CartItem>): CartSummary {
        var totalOriginalPrice = 0.0
        var finalPrice = 0.0

        cartItems.forEach { item ->
            val product = productRepository.getProductById(item.productId)
            val itemTotalPrice = product?.price.toString().toInt() * item.quantity
            totalOriginalPrice += itemTotalPrice

            // محاسبه قیمت با تخفیف برای هر آیتم
            val discountPercentage = product?.discount.toString().toInt() / 100.0
            val discountedPrice = itemTotalPrice * (1 - discountPercentage)
            finalPrice += discountedPrice
        }

        val totalDiscountAmount = totalOriginalPrice - finalPrice

        return CartSummary(
            totalOriginalPrice = totalOriginalPrice,
            totalDiscountAmount = totalDiscountAmount,
            finalPrice = finalPrice
        )
    }
}
