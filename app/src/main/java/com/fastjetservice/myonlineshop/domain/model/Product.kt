package com.fastjetservice.myonlineshop.domain.model

/**
 * مدل داده اصلی برای یک محصول در لایه Domain.
 * این مدل، داده "تمیز" و مستقل از لایه‌های دیگر است.
 */
data class Product(
    val id: Long,
    val name: String,
    val description: String,
    val rate: Int,
    val feature: String,
    val category: String,
    val price: Int,
    val discount: Int
)
