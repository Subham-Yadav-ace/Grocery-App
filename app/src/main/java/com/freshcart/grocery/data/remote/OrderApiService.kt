package com.freshcart.grocery.data.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface OrderApiService {
    @POST("orders")
    suspend fun placeOrder(@Body request: OrderRequest): Response<Any>
}
