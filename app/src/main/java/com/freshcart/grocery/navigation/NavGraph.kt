package com.freshcart.grocery.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.freshcart.grocery.ui.screens.CartScreen
import com.freshcart.grocery.ui.screens.CartScreen
import com.freshcart.grocery.ui.screens.CheckoutScreen
import com.freshcart.grocery.ui.screens.HomeScreen
import com.freshcart.grocery.ui.screens.OrderConfirmationScreen
import com.freshcart.grocery.ui.screens.SplashScreen
import com.freshcart.grocery.ui.screens.LoginScreen
import com.freshcart.grocery.ui.screens.SignupScreen
import com.freshcart.grocery.viewmodel.CartViewModel
import com.freshcart.grocery.viewmodel.ProductViewModel
import com.freshcart.grocery.viewmodel.AuthViewModel
import androidx.compose.ui.platform.LocalContext
import com.freshcart.grocery.GroceryApplication
import com.freshcart.grocery.data.remote.RetrofitClient
import com.freshcart.grocery.data.repository.AuthRepository
import kotlinx.coroutines.launch

@Composable
fun NavGraph(
    navController: NavHostController,
    cartViewModel: CartViewModel
) {
    val context = LocalContext.current
    val application = context.applicationContext as GroceryApplication
    val authRepository = AuthRepository(RetrofitClient.authApiService, application.tokenManager)
    val authViewModel: AuthViewModel = viewModel(factory = AuthViewModel.Factory(authRepository))

    // Shared ProductViewModel — scoped to the NavGraph host
    val productViewModel: ProductViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {

        // ── Splash ───────────────────────────────────────
        composable(Routes.SPLASH) {
            SplashScreen(navController = navController)
        }

        // ── Auth ─────────────────────────────────────────
        composable(Routes.LOGIN) {
            LoginScreen(navController = navController, authViewModel = authViewModel)
        }

        composable(Routes.SIGNUP) {
            SignupScreen(navController = navController, authViewModel = authViewModel)
        }

        // ── Home ─────────────────────────────────────────
        composable(Routes.HOME) {
            HomeScreen(
                navController    = navController,
                cartViewModel    = cartViewModel,
                productViewModel = productViewModel
            )
        }

        // ── Cart ─────────────────────────────────────────
        composable(Routes.CART) {
            CartScreen(
                navController = navController,
                cartViewModel = cartViewModel
            )
        }

        // ── Checkout ─────────────────────────────────────
        composable(Routes.CHECKOUT) {
            CheckoutScreen(
                navController = navController,
                cartViewModel = cartViewModel
            )
        }

        // ── Order Confirmation ────────────────────────────
        composable(Routes.ORDER_CONFIRM) {
            OrderConfirmationScreen(navController = navController)
        }
    }
}
