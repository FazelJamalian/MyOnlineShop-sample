package com.fastjetservice.myonlineshop.data.remote.dto.model

import com.google.gson.annotations.SerializedName

data class UserDto(
    @SerializedName("id") val id: Long,
    @SerializedName("name") val name: String?,
    @SerializedName("avatar") val avatar: String?,
    @SerializedName("phone") val phone: String,
    @SerializedName("email") val email: String?,
    @SerializedName("birthday") val birthday: String?, // Format: "YYYY-MM-DD"
    @SerializedName("gender") val genderEnum: GenderEnum?
)

enum class GenderEnum {
    @SerializedName("MALE")
    MALE,

    @SerializedName("FEMALE")
    FEMALE
}