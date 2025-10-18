package com.fastjetservice.myonlineshop.data.remote.dto.model

import com.fastjetservice.myonlineshop.data.local.db.entity.ProductEntity
import com.fastjetservice.myonlineshop.domain.model.SingleProduct
import com.google.gson.annotations.SerializedName

/**
 * این کلاس یک Data Transfer Object برای محصول است.
 * از این کلاس برای تبدیل داده‌های JSON دریافت شده از سرور به آبجکت‌های کاتلین استفاده می‌شود.
 */
data class SingleProductDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("rate") val rate: Int,
    @SerializedName("description") val description: String,
    @SerializedName("price") val price: Int,
    @SerializedName("discount") val discount: Int,
    @SerializedName("feature") val feature: String,
    @SerializedName("images") val images: ArrayList<OrderImage>,
    @SerializedName("comments") val comments: ArrayList<OrderComment>,
) {
    fun toEntity(): ProductEntity {
        return ProductEntity(
            id = id,
            name = name,
            image = images[0].toString(),
            price = price.toString(),
            discount = discount.toString()
        )
    }

    fun toDomain(): SingleProduct {
        return SingleProduct(
            id = id,
            name = name,
            rate = rate,
            description = description,
            price = price,
            discount = discount,
            feature = feature,
            images = images,
            comments = comments
        )
    }

}

data class OrderImage(
    val id: Int,
    val image: String,
)

data class OrderComment(
    val username: String,
    val body: String,
)