package com.fastjetservice.myonlineshop.domain.model

/**
 * مدل داده اصلی برای یک محصول در لایه Domain.
 * این مدل، داده "تمیز" و مستقل از لایه‌های دیگر است.
 */
data class Product(
    val id: Int,
    val name: String,
    val image: String?,
    val price: String,
    val discount: String?
)

