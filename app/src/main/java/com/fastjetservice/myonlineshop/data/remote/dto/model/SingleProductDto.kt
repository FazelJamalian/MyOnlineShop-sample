package com.fastjetservice.myonlineshop.data.remote.dto.model

import com.google.gson.annotations.SerializedName

/**
 * این کلاس یک Data Transfer Object برای محصول است.
 * از این کلاس برای تبدیل داده‌های JSON دریافت شده از سرور به آبجکت‌های کاتلین استفاده می‌شود.
 */
data class SingleProductDto(
    @SerializedName("id") val id: Long,
    @SerializedName("name") val name: String,
    @SerializedName("rate") val rate: Int,
    @SerializedName("description") val description: String,
    @SerializedName("discount") val discount: Int,
    @SerializedName("price") val price: Int,
    @SerializedName("feature") val feature: String,
    @SerializedName("images") val images: ArrayList<OrderImage>,
    @SerializedName("comments") val comments: ArrayList<OrderComment>,
)

data class OrderImage(
    val id: Int,
    val image: String,
)

data class OrderComment(
    val username: String,
    val body: String,
)