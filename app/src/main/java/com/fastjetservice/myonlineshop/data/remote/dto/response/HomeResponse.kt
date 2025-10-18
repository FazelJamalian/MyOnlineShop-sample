package com.fastjetservice.myonlineshop.data.remote.dto.response

import com.google.gson.annotations.SerializedName

data class HomeResponse(
    @SerializedName("banners")
    val banners: ArrayList<HomeBannersResponse>,
    @SerializedName("orders")
    val products: ArrayList<HomeProductResponse>,
    @SerializedName("category")
    val categories: ArrayList<HomeCategoryResponse>
)


data class HomeBannersResponse(
    val image: String,
    val link: String,
)

data class HomeCategoryResponse(
    val id: Int,
    val name: String?,
    val image: String?
)

data class HomeProductResponse(
    val id: Int,
    val image: String?,
    val name: String,
    val price: String,
    val discount: String?,
)