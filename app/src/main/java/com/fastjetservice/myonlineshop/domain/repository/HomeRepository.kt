package com.fastjetservice.myonlineshop.domain.repository

import com.fastjetservice.myonlineshop.data.remote.dto.response.HomeResponse

interface HomeRepository {
    suspend fun getHomeData(): HomeResponse
}