package com.fastjetservice.myonlineshop.domain.model

data class ProductPopular(
    val imgId: Int,
    val title: String,
    val oldPrice: String,
    val newPrice: String,
    val discount: String,
    val hasDiscount: Boolean = false,
    val isBookMarked: Boolean = false
)
