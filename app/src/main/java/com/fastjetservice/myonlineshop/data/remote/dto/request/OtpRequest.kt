package com.fastjetservice.myonlineshop.data.remote.dto.request

import com.google.gson.annotations.SerializedName

data class OtpRequest(
    @SerializedName("identifier")
    val identifier: String
)