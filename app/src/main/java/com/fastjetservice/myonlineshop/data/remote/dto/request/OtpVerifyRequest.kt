package com.fastjetservice.myonlineshop.data.remote.dto.request

import com.google.gson.annotations.SerializedName

data class OtpVerifyRequest(
    @SerializedName("email")
    val identifier: String,
    @SerializedName("code")
    val otp: String
)
