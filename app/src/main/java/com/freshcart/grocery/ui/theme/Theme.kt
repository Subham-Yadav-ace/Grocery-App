package com.freshcart.grocery.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// Light color scheme — White background with Green primary
private val FreshCartColorScheme = lightColorScheme(
    primary          = Green500,
    onPrimary        = White,
    primaryContainer = Green100,
    onPrimaryContainer = Green700,
    secondary        = Orange500,
    onSecondary      = White,
    background       = White,
    onBackground     = TextPrimary,
    surface          = Surface,
    onSurface        = TextPrimary,
    error            = Red400,
    onError          = White
)

@Composable
fun FreshCartTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = FreshCartColorScheme,
        typography  = FreshCartTypography,
        content     = content
    )
}
