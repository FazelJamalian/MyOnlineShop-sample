package com.fastjetservice.myonlineshop.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.fastjetservice.myonlineshop.data.local.db.entity.UserEntity

@Dao
interface UserDao {

    // Add/update user
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    @Update
    suspend fun updateUser(user: UserEntity)

    @Query("SELECT * FROM user LIMIT 1")
    fun getUser(): UserEntity?

    // Delete user
    @Query("DELETE FROM user")
    suspend fun clearUser()
}