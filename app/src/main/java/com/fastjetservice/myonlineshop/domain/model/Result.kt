package com.fastjetservice.myonlineshop.domain.model

import com.fastjetservice.myonlineshop.data.remote.dto.response.VerifyOtpResponse


sealed class Result {
    data class Success(val authResponse: VerifyOtpResponse) : Result()
    data class Error(val message: String) : Result()
}
