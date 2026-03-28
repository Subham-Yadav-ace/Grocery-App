package com.freshcart.grocery.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.freshcart.grocery.ui.screens.CartScreen
import com.freshcart.grocery.ui.screens.CategoryScreen
import com.freshcart.grocery.ui.screens.CheckoutScreen
import com.freshcart.grocery.ui.screens.HomeScreen
import com.freshcart.grocery.ui.screens.OrderConfirmationScreen
import com.freshcart.grocery.ui.screens.ProductListScreen
import com.freshcart.grocery.ui.screens.SplashScreen
import com.freshcart.grocery.viewmodel.CartViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    cartViewModel: CartViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH   // App always starts at Splash
    ) {

        // ── Splash ───────────────────────────────────────
        composable(Routes.SPLASH) {
            SplashScreen(navController = navController)
        }

        // ── Home ─────────────────────────────────────────
        composable(Routes.HOME) {
            HomeScreen(
                navController  = navController,
                cartViewModel  = cartViewModel
            )
        }

        // ── Category ─────────────────────────────────────
        composable(Routes.CATEGORY) {
            CategoryScreen(navController = navController)
        }

        // ── Product List (receives categoryName argument) ─
        composable(
            route = Routes.PRODUCT_LIST,
            arguments = listOf(
                navArgument("categoryName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val categoryName = backStackEntry.arguments?.getString("categoryName") ?: ""
            ProductListScreen(
                navController  = navController,
                categoryName   = categoryName,
                cartViewModel  = cartViewModel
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
