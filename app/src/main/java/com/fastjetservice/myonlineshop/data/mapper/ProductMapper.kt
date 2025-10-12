package com.fastjetservice.myonlineshop.data.mapper

import com.fastjetservice.myonlineshop.data.local.db.entity.ProductEntity
import com.fastjetservice.myonlineshop.data.remote.dto.model.SingleProductDto
import com.fastjetservice.myonlineshop.domain.model.CartItem
import com.fastjetservice.myonlineshop.domain.model.Product

/**
 * این فایل شامل توابع الحاقی (extension functions) برای تبدیل مدل‌های مختلف محصول است.
 * این توابع به عنوان پل ارتباطی بین لایه‌های Data (DTO, Entity) و Domain (Model) عمل می‌کنند.
 */

//--- تبدیل از DTO (مدل شبکه) ---

fun SingleProductDto.toProduct(): Product {
    return Product(
        id = id,
        name = name,
        description = description,
        rate = rate,
        feature = feature,
        category = category,
        price = price,
        discount = discount
    )
}

fun SingleProductDto.toProductEntity(): ProductEntity {
    return ProductEntity(
        id = id,
        name = name,
        description = description,
        rate = rate,
        feature = feature,
        category = category,
        price = price,
        discount = discount
    )
}

//--- تبدیل از Entity (مدل پایگاه داده) ---

fun ProductEntity.toProduct(): Product {
    return Product(
        id = id,
        name = name,
        description = description,
        rate = rate,
        feature = feature,
        category = category,
        price = price,
        discount = discount
    )
}

//--- تبدیل به مدل‌های سبد خرید ---

fun Product.toCartItem(): CartItem {
    return CartItem(
        productId = id,
        quantity = 1 // هنگام افزودن به سبد خرید، تعداد اولیه 1 است
    )
}


