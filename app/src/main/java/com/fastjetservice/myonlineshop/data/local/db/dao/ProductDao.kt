package com.fastjetservice.myonlineshop.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.fastjetservice.myonlineshop.data.local.db.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    // Add/update product
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProducts(products: List<ProductEntity>)

    // Get all products
    @Query("SELECT * FROM products")
    fun getProducts(): Flow<List<ProductEntity>>
    // Get product by id
    @Query("SELECT * FROM products WHERE id = :id")
    fun getProductById(id: Long): ProductEntity?

    // Delete all products
    @Query("DELETE FROM products")
    suspend fun clearProducts()
}