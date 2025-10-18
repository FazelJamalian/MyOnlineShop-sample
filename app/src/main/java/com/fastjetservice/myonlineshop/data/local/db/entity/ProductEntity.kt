package com.fastjetservice.myonlineshop.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.fastjetservice.myonlineshop.domain.model.Product

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey val id: Int,
    val image: String? = " ",
    val name: String,
    val price: String,
    val discount: String?,
) {
    fun toDomain(): Product {
        return Product(
            id = id,
            image = image,
            name = name,
            price = price,
            discount = discount
        )
    }

}




