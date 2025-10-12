package com.fastjetservice.myonlineshop.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.fastjetservice.myonlineshop.domain.model.CartItem

@Entity(tableName = "cart_items")
data class CartEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int? ,
    val productId: Long,
    val quantity: Int?
) {
    fun CartEntity.toCartItem(): CartItem {
        return CartItem(
            productId = productId,
            quantity = quantity ?: 1
        )
    }
}