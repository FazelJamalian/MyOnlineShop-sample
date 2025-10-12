package com.fastjetservice.myonlineshop.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.fastjetservice.myonlineshop.domain.model.User

@Entity(tableName = "user")
data class UserEntity(
    @PrimaryKey
    val id: Long,
    val name: String?,
    val avatar: String?,
    val phone: String,
    val email: String?,
    val birthday: String?,
    val gender: String?,
) {
    fun toUser(): User {
        return User(
            id = id ,
            name = name,
            avatar = avatar,
            phone = phone,
            email = email,
            birthday = birthday,
            gender = gender,
        )
    }
}
