package com.fastjetservice.myonlineshop.data.repository

import com.fastjetservice.myonlineshop.data.remote.api.ApiService
import com.fastjetservice.myonlineshop.data.remote.dto.response.HomeResponse
import com.fastjetservice.myonlineshop.domain.repository.HomeRepository
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(private val api: ApiService) : HomeRepository {
    override suspend fun getHomeData(): HomeResponse {
        val response = api.getHomeApi()
        return response
    }

}