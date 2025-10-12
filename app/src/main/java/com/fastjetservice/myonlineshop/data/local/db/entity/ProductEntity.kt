package com.fastjetservice.myonlineshop.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.fastjetservice.myonlineshop.domain.model.Product

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey val id: Long,
    val name: String,
    val description: String,
    val rate: Int,
    val feature: String,
    val category: String,
    val price: Int,
    val discount: Int
) {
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
}
