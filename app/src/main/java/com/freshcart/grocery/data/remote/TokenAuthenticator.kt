package com.freshcart.grocery.data.remote

import com.freshcart.grocery.data.local.TokenManager
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route

class TokenAuthenticator(
    private val tokenManager: TokenManager,
    private val apiServiceProvider: () -> AuthApiService
) : Authenticator {

    override fun authenticate(route: Route?, response: Response): Request? {
        val refreshToken = runBlocking { tokenManager.refreshToken.firstOrNull() }
        if (refreshToken.isNullOrEmpty()) {
            return null
        }

        var newAccessToken: String? = null
        runBlocking {
            try {
                // The backend strictly expects the refresh token without the "Bearer " prefix!
                val rawRefreshToken = refreshToken.removePrefix("Bearer ").trim()
                val apiResponse = apiServiceProvider().refreshToken(rawRefreshToken)
                if (apiResponse.isSuccessful) {
                    val body = apiResponse.body()
                    newAccessToken = body?.accessToken
                    val newRefreshToken = body?.refreshToken ?: refreshToken
                    if (newAccessToken != null) {
                        tokenManager.saveTokens(newAccessToken!!, newRefreshToken)
                    } else {
                        tokenManager.clearTokens()
                    }
                } else {
                    tokenManager.clearTokens()
                }
            } catch (e: Exception) {
                tokenManager.clearTokens()
            }
        }

        return if (!newAccessToken.isNullOrBlank()) {
            val cleanToken = newAccessToken!!.trim().replace("\n", "").replace("\r", "")
            val isBearer = cleanToken.lowercase().startsWith("bearer")
            val pureToken = if (isBearer) cleanToken.substring(6).trim() else cleanToken
            
            response.request.newBuilder()
                .header("Authorization", "Bearer $pureToken")
                .build()
        } else {
            null
        }
    }
}
