package com.fastjetservice.myonlineshop.domain.model

data class User(
    val id: Long,
    val name: String?,
    val avatar: String?,
    val phone: String?,
    val email: String?,
    val birthday: String?,
    val gender: String?,
)
