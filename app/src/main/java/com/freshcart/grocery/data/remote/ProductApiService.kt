package com.freshcart.grocery.data.remote

import retrofit2.http.GET
import retrofit2.http.Header

interface ProductApiService {
    @GET("products")
    suspend fun getProducts(
        @Header("Authorization") authorization: String
    ): List<ApiProduct>
}
