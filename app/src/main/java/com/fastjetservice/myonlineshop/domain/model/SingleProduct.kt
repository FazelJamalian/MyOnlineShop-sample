package com.fastjetservice.myonlineshop.domain.model

import com.fastjetservice.myonlineshop.data.remote.dto.model.OrderComment
import com.fastjetservice.myonlineshop.data.remote.dto.model.OrderImage


data class SingleProduct(
    val id: Int,
    val name: String,
    val rate: Int,
    val description: String,
    val price: Int,
    val discount: Int,
    val feature: String,
    val images: ArrayList<OrderImage>,
    val comments: ArrayList<OrderComment>
)

data class OrderImage(
    val id: Int,
    val image: String,
)

data class OrderComment(
    val username: String,
    val body: String,
)
