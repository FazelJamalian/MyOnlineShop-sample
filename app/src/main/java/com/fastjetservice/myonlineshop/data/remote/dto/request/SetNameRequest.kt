package com.fastjetservice.myonlineshop.data.remote.dto.request

import com.google.gson.annotations.SerializedName

data class SetNameRequest(
    @SerializedName("email")
    val email: String,
    @SerializedName("name")
    val name: String

)
