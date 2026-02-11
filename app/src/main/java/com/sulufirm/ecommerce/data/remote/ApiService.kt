package com.sulufirm.ecommerce.data.remote

import com.sulufirm.ecommerce.data.remote.dto.LoginRequest
import com.sulufirm.ecommerce.data.remote.dto.LoginResponse
import com.sulufirm.ecommerce.data.remote.dto.ProductDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {
    @POST("login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>
    
    @GET("products")
    suspend fun getProducts(): Response<List<ProductDto>>
    
    @GET("products/search")
    suspend fun searchProducts(@Query("q") query: String): Response<List<ProductDto>>
}
