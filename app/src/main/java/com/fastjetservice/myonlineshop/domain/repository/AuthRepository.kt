package com.fastjetservice.myonlineshop.domain.repository

import com.fastjetservice.myonlineshop.data.remote.dto.model.GeneralResponse
import com.fastjetservice.myonlineshop.data.remote.dto.response.OtpResponse
import com.fastjetservice.myonlineshop.data.remote.dto.response.VerifyOtpResponse
import com.fastjetservice.myonlineshop.domain.model.User

interface AuthRepository {
    suspend fun requestOtp(identifier: String): GeneralResponse
    suspend fun verifyOtp(identifier: String, code: String): VerifyOtpResponse
    suspend fun getUser(): User?
    suspend fun logout(): Boolean
}
