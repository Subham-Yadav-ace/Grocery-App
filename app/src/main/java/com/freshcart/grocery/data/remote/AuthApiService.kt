package com.freshcart.grocery.data.remote

import com.freshcart.grocery.model.LoginRequest
import com.freshcart.grocery.model.LoginResponse
import com.freshcart.grocery.model.RefreshResponse
import com.freshcart.grocery.model.SignupRequest
import com.freshcart.grocery.model.SignupResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface AuthApiService {

    @POST("auth/logIn")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @POST("auth/signUp")
    suspend fun signup(@Body request: SignupRequest): Response<SignupResponse>

    @GET("auth/refresh")
    suspend fun refreshToken(@Query("refresh_token") refreshToken: String): Response<RefreshResponse>
}
