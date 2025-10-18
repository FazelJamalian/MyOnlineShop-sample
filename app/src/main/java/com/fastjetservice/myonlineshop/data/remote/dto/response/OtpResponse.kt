package com.fastjetservice.myonlineshop.data.remote.dto.response

import com.google.gson.annotations.SerializedName

data class OtpResponse(
    @SerializedName("code")
    val otp: String
)