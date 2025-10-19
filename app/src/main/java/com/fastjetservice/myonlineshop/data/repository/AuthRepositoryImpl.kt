package com.fastjetservice.myonlineshop.data.repository

import com.fastjetservice.myonlineshop.data.local.db.dao.UserDao
import com.fastjetservice.myonlineshop.data.local.db.entity.UserEntity
import com.fastjetservice.myonlineshop.data.local.ds.DataStoreManager
import com.fastjetservice.myonlineshop.data.remote.api.ApiService
import com.fastjetservice.myonlineshop.data.remote.dto.model.GeneralResponse
import com.fastjetservice.myonlineshop.data.remote.dto.request.OtpRequest
import com.fastjetservice.myonlineshop.data.remote.dto.request.OtpVerifyRequest
import com.fastjetservice.myonlineshop.data.remote.dto.request.SetNameRequest
import com.fastjetservice.myonlineshop.domain.model.User
import com.fastjetservice.myonlineshop.domain.repository.AuthRepository
import javax.inject.Inject


class AuthRepositoryImpl @Inject constructor(
    private val api: ApiService,
    private val userDao: UserDao,
    private val ds: DataStoreManager
) : AuthRepository {

    override suspend fun requestOtp(email: String): GeneralResponse {
        return api.requestOtpApi(OtpRequest(email))
    }

    override suspend fun verifyOtp(email: String, code: String): GeneralResponse {
        val response = api.verifyOtpApi(OtpVerifyRequest(email, code))
        val result = GeneralResponse(response.success, response.message)
        if (response.success) {

            val entity = UserEntity(
                id = response.user?.id ?: 0,
                name = response.user?.name,
                avatar = response.user?.avatar,
                phone = response.user?.phone ?: "",
                email = response.user?.email,
                birthday = response.user?.birthday,
                gender = response.user?.genderEnum?.toString()
            )

            // ذخیره در Room
            userDao.insertUser(entity)
            //DataStore ذخیره وضعیت لاگین در
            ds.saveLoginState(true)
        }
        return result
    }

    override suspend fun getUserName(email: String): GeneralResponse {
        val response = api.getUserName(OtpRequest(email))
        val result = GeneralResponse(response.success, response.message)
        return result
    }

    override suspend fun setUserName(email: String,name: String): GeneralResponse {
        val response = api.setUserName(SetNameRequest(email = email, name = name))
        val result = GeneralResponse(response.success, response.message)
        return result
    }

    override suspend fun getUser(): User? {
        userDao.getUser()?.let { entity ->
            return entity.toUser()
        }
        return null
    }

    override suspend fun logout(): Boolean {
        userDao.clearUser()
        ds.saveLoginState(false)
        return true
    }

}
