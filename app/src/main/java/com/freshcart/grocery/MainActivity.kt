package com.freshcart.grocery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.freshcart.grocery.data.remote.RetrofitClient
import com.freshcart.grocery.navigation.NavGraph
import com.freshcart.grocery.ui.theme.FreshCartTheme
import com.freshcart.grocery.viewmodel.CartViewModel
import com.freshcart.grocery.viewmodel.CartViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FreshCartTheme {
                // Surface fills the whole screen with white background
                Surface(modifier = Modifier.fillMaxSize()) {
                    // Create a single NavController for the whole app
                    val navController = rememberNavController()
                    // Create a single CartViewModel shared across all screens,
                    // injecting the authenticated OrderApiService
                    val cartViewModel: CartViewModel = viewModel(
                        factory = CartViewModelFactory(RetrofitClient.orderApiService)
                    )
                    // Launch the navigation graph
                    NavGraph(
                        navController = navController,
                        cartViewModel = cartViewModel
                    )
                }
            }
        }
    }
}
