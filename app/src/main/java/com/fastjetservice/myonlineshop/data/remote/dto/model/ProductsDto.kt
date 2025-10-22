package com.fastjetservice.myonlineshop.data.remote.dto.model

import com.fastjetservice.myonlineshop.data.local.db.entity.ProductEntity
import com.fastjetservice.myonlineshop.domain.model.Product

data class ProductsDto(
    val id: Int,
    val name: String,
    val image: String?,
    val price: String,
    val discount: String?
){
    fun toDomain(): Product {
        return Product(
            id = id,
            name = name,
            image = image,
            price = price,
            discount = discount)
    }
    fun toEntity(): ProductEntity{
        return ProductEntity(
            id = id,
            name = name,
            image = image,
            price = price,
            discount = discount
        )
    }
}
