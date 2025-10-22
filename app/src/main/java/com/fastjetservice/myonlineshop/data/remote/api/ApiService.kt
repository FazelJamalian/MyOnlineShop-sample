package com.fastjetservice.myonlineshop.data.remote.api

import com.fastjetservice.myonlineshop.data.remote.dto.model.GeneralResponse
import com.fastjetservice.myonlineshop.data.remote.dto.model.SingleProductDto
import com.fastjetservice.myonlineshop.data.remote.dto.request.OtpRequest
import com.fastjetservice.myonlineshop.data.remote.dto.request.OtpVerifyRequest
import com.fastjetservice.myonlineshop.data.remote.dto.request.SetNameRequest
import com.fastjetservice.myonlineshop.data.remote.dto.response.BannersResponse
import com.fastjetservice.myonlineshop.data.remote.dto.response.CategoriesResponse
import com.fastjetservice.myonlineshop.data.remote.dto.response.HomeResponse
import com.fastjetservice.myonlineshop.data.remote.dto.response.ProductsResponse
import com.fastjetservice.myonlineshop.data.remote.dto.response.VerifyOtpResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

/**
 * این اینترفیس برای تعریف نقاط پایانی (endpoints) مربوط به API فروشگاه استفاده می‌شود.
 * هر متد در این اینترفیس یک درخواست HTTP به سرور را نشان می‌دهد.
 * کتابخانه Retrofit از این اینترفیس برای تولید کدهای مربوط به شبکه استفاده می‌کند.
 */

interface ApiService {
    @POST("api/req-otp")
    suspend fun requestOtpApi(
        @Body request: OtpRequest
    ): GeneralResponse

    @POST("api/login")
    suspend fun verifyOtpApi(
        @Body request: OtpVerifyRequest
    ): VerifyOtpResponse

    @POST("api/get/name")
    suspend fun getUserName(
        @Body request: OtpRequest
    ): GeneralResponse

    @POST("api/set/name")
    suspend fun setUserName(
        @Body request: SetNameRequest
    ): GeneralResponse

    @GET("api/banners")
    suspend fun getBannersApi(): ArrayList<BannersResponse>

    @GET("/api/products")
    suspend fun getProductsApi(): ArrayList<ProductsResponse>

    @GET("api/categories")
    suspend fun getCategoriesApi(): ArrayList<CategoriesResponse>

    @GET("api/home")
    suspend fun getHomeApi(): HomeResponse

    @GET("/api/single-product")
    suspend fun getProductByIdApi(
        @Query("id") id: Int
    ): SingleProductDto
}