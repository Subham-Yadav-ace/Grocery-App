package com.freshcart.grocery.data.remote

import android.util.Log
import com.freshcart.grocery.data.local.TokenManager
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(private val tokenManager: TokenManager) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val requestBuilder = chain.request().newBuilder()
        val rawToken = runBlocking { tokenManager.accessToken.firstOrNull() }
        val cleanToken = rawToken?.trim()?.replace("\n", "")?.replace("\r", "")

        if (!cleanToken.isNullOrBlank()) {
            val isBearer = cleanToken.lowercase().startsWith("bearer")
            val pureToken = if (isBearer) cleanToken.substring(6).trim() else cleanToken
            Log.d("AUTH_DEBUG", "REQ ${chain.request().url} | Token: ${pureToken.take(20)}...")
            requestBuilder.addHeader("Authorization", "Bearer $pureToken")
        } else {
            Log.d("AUTH_DEBUG", "REQ ${chain.request().url} | NO TOKEN")
        }
        val resp = chain.proceed(requestBuilder.build())
        Log.d("AUTH_DEBUG", "RSP ${resp.code} for ${chain.request().url}")
        return resp
    }
}
