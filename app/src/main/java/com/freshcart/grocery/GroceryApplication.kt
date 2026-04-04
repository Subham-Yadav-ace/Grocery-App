package com.freshcart.grocery

import android.app.Application
import com.freshcart.grocery.data.local.TokenManager
import com.freshcart.grocery.data.remote.RetrofitClient

class GroceryApplication : Application() {
    lateinit var tokenManager: TokenManager
        private set

    override fun onCreate() {
        super.onCreate()
        tokenManager = TokenManager(this)
        RetrofitClient.initialize(tokenManager)
    }
}
