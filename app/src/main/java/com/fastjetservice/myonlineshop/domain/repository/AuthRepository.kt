package com.fastjetservice.myonlineshop.domain.repository

import com.fastjetservice.myonlineshop.data.remote.dto.model.GeneralResponse
import com.fastjetservice.myonlineshop.domain.model.User

interface AuthRepository {
    suspend fun requestOtp(email: String): GeneralResponse
    suspend fun verifyOtp(email: String, code: String): GeneralResponse
    suspend fun getUserName(email: String): GeneralResponse
    suspend fun setUserName(email: String, name: String): GeneralResponse
    suspend fun getUser(): User?
    suspend fun logout(): Boolean
}
