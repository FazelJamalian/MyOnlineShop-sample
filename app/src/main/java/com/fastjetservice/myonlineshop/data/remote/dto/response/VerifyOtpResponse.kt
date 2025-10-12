package com.fastjetservice.myonlineshop.data.remote.dto.response

import com.fastjetservice.myonlineshop.data.remote.dto.model.UserDto
import com.google.gson.annotations.SerializedName

data class VerifyOtpResponse(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("message")
    val message: String,
    @SerializedName("user")
    val user: UserDto?
)
