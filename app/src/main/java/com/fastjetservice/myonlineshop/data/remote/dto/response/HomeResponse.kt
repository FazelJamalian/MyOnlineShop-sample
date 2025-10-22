package com.fastjetservice.myonlineshop.data.remote.dto.response

import com.google.gson.annotations.SerializedName

data class HomeResponse(
    @SerializedName("banners")
    val banners: ArrayList<BannersResponse>,
    @SerializedName("orders")
    val products: ArrayList<ProductsResponse>,
    @SerializedName("category")
    val categories: ArrayList<CategoriesResponse>
)






