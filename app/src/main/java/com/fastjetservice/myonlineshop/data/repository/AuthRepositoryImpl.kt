package com.fastjetservice.myonlineshop.data.repository

import com.fastjetservice.myonlineshop.data.local.db.dao.UserDao
import com.fastjetservice.myonlineshop.data.local.db.entity.UserEntity
import com.fastjetservice.myonlineshop.data.local.ds.DataStoreManager
import com.fastjetservice.myonlineshop.data.remote.api.ApiService
import com.fastjetservice.myonlineshop.data.remote.dto.model.GeneralResponse
import com.fastjetservice.myonlineshop.data.remote.dto.request.OtpRequest
import com.fastjetservice.myonlineshop.data.remote.dto.request.OtpVerifyRequest
import com.fastjetservice.myonlineshop.data.remote.dto.response.VerifyOtpResponse
import com.fastjetservice.myonlineshop.domain.model.User
import com.fastjetservice.myonlineshop.domain.repository.AuthRepository
import javax.inject.Inject


class AuthRepositoryImpl @Inject constructor(
    private val api: ApiService,
    private val userDao: UserDao,
    private val ds: DataStoreManager
) : AuthRepository {

    override suspend fun requestOtp(identifier: String): GeneralResponse {
        return api.requestOtpApi(OtpRequest(identifier))
    }

    override suspend fun verifyOtp(identifier: String, code: String): VerifyOtpResponse {

        val response = api.verifyOtpApi(OtpVerifyRequest(identifier, code))

        val entity = UserEntity(
            id = response.user?.id ?: 0,
            name = response.user?.name,
            avatar = response.user?.avatar,
            phone = response.user?.phone ?: "",
            email = response.user?.email,
            birthday = response.user?.birthday,
            gender = response.user?.genderEnum?.toString()
        )
        userDao.insertUser(entity)

        // ذخیره در Room
        ds.saveLoginState(true)

        return response
    }

    override suspend fun getUser(): User? {
        userDao.getUser()?.let { entity ->
            return entity.toUser()
        }
        return null
    }

    override suspend fun logout(): Boolean {
        //..................TODO
        ds.saveLoginState(false)
        return true
    }

}
