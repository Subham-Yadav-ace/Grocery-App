package com.freshcart.grocery.data.repository

import com.freshcart.grocery.data.local.TokenManager
import com.freshcart.grocery.data.remote.AuthApiService
import com.freshcart.grocery.model.LoginRequest
import com.freshcart.grocery.model.SignupRequest

class AuthRepository(
    private val authApiService: AuthApiService,
    private val tokenManager: TokenManager
) {

    suspend fun login(request: LoginRequest): Result<Unit> {
        return try {
            val response = authApiService.login(request)
            if (response.isSuccessful) {
                val body = response.body()
                val access = body?.accessToken
                val refresh = body?.refreshToken
                if (!access.isNullOrEmpty() && !refresh.isNullOrEmpty()) {
                    tokenManager.saveTokens(access, refresh)
                    Result.success(Unit)
                } else {
                    Result.failure(Exception("Tokens missing in response"))
                }
            } else {
                val errorMsg = response.errorBody()?.string() ?: "Login Failed: ${response.code()}"
                Result.failure(Exception(errorMsg))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun signup(request: SignupRequest): Result<Unit> {
        return try {
            val response = authApiService.signup(request)
            if (response.isSuccessful) {
                val body = response.body()
                val access = body?.accessToken
                val refresh = body?.refreshToken
                if (!access.isNullOrEmpty() && !refresh.isNullOrEmpty()) {
                    tokenManager.saveTokens(access, refresh)
                    Result.success(Unit)
                } else {
                    // Signup succeeded but returned no tokens — auto-login to get them
                    login(LoginRequest(phone_number = request.phone_number, password = request.password))
                }
            } else {
                val errorMsg = response.errorBody()?.string() ?: "Signup Failed: ${response.code()}"
                Result.failure(Exception(errorMsg))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun logout() {
        tokenManager.clearTokens()
    }
}
