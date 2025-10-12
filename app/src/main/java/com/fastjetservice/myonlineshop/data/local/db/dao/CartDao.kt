package com.fastjetservice.myonlineshop.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.fastjetservice.myonlineshop.data.local.db.entity.CartEntity
import com.fastjetservice.myonlineshop.data.local.db.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {
    //Add/update cart item
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCartItem(products: CartEntity)

    //Get all cart items
    @Query("SELECT * FROM cart_items")
    fun getCartItems(): Flow<List<CartEntity>>
    //Get cart item by id
    @Query("SELECT * FROM products WHERE id = :id")
    suspend fun getProductById(id: Long): ProductEntity?

    //Delete cart item
    @Query("DELETE FROM cart_items WHERE id = :id")
    suspend fun deleteCartItem(id: Long)
    //Delete all cart items
    @Query("DELETE FROM cart_items")
    suspend fun clearProducts()
}