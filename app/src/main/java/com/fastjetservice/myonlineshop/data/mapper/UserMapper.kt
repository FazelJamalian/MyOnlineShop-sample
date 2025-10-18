package com.fastjetservice.myonlineshop.data.mapper

import com.fastjetservice.myonlineshop.data.remote.dto.model.UserDto
import com.fastjetservice.myonlineshop.domain.model.User

object UserMapper {
    fun UserDto.toUser(): User {
        return User(
            id = id,
            name = name,
            avatar = avatar,
            phone = phone ?: "",
            email = email,
            birthday = birthday,
            gender = genderEnum.toString(),
        )
    }

}