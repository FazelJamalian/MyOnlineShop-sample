package com.fastjetservice.myonlineshop.data.mapper

import com.fastjetservice.myonlineshop.data.local.db.entity.UserEntity
import com.fastjetservice.myonlineshop.data.remote.dto.model.UserDto
import com.fastjetservice.myonlineshop.domain.model.User

fun UserDto.toUser(): User {
    return User(
        id = id ?: 0,
        name = name,
        avatar = avatar,
        phone = phone ?: "",
        email = email,
        birthday = birthday,
        gender = genderEnum.toString(),
    )
}

fun UserEntity.toUser(): User {
    return User(
        id = id,
        name = name,
        avatar = avatar,
        phone = phone,
        email = email,
        birthday = birthday,
        gender = gender,
    )
}
