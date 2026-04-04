package com.freshcart.grocery.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.freshcart.grocery.navigation.Routes
import com.freshcart.grocery.GroceryApplication
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController) {

    // Controls whether the content is visible (for fade-in animation)
    var visible by remember { mutableStateOf(false) }

    // Animate opacity from 0→1 over 800ms when `visible` becomes true
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = 800),
        label = "splash_fade"
    )

    val context = LocalContext.current
    val tokenManager = (context.applicationContext as GroceryApplication).tokenManager

    // Side-effect: runs once when the composable enters the screen
    LaunchedEffect(Unit) {
        visible = true          // trigger fade-in
        delay(2000)             // stay on screen for 2 seconds total
        
        val token = tokenManager.accessToken.firstOrNull()
        if (!token.isNullOrEmpty()) {
            navController.navigate(Routes.HOME) {
                popUpTo(Routes.SPLASH) { inclusive = true }
            }
        } else {
            navController.navigate(Routes.LOGIN) {
                popUpTo(Routes.SPLASH) { inclusive = true }
            }
        }
    }

    // ── UI ────────────────────────────────────────────────
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.alpha(alpha)
        ) {
            // App icon (emoji)
            Text(
                text = "🛒",
                fontSize = 80.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            // App name
            Text(
                text = "FreshCart",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Tagline
            Text(
                text = "Fresh groceries at your door",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }
    }
}
