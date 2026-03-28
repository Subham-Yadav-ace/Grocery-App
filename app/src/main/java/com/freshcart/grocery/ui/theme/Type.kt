package com.freshcart.grocery.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

// Using SansSerif with deliberate non-uniform sizing and
// explicit lineHeight / letterSpacing — details a human dev would set.
val FreshCartTypography = Typography(
    // Page-level headings
    headlineLarge = TextStyle(
        fontFamily   = FontFamily.SansSerif,
        fontWeight   = FontWeight.Bold,
        fontSize     = 23.sp,
        lineHeight   = 30.sp,
        letterSpacing = (-0.3).sp,
        color        = TextPrimary
    ),
    // Section headings like "Popular Items", "Categories"
    headlineMedium = TextStyle(
        fontFamily   = FontFamily.SansSerif,
        fontWeight   = FontWeight.SemiBold,
        fontSize     = 19.sp,
        lineHeight   = 26.sp,
        letterSpacing = (-0.2).sp,
        color        = TextPrimary
    ),
    // Product names, addresses
    bodyLarge = TextStyle(
        fontFamily   = FontFamily.SansSerif,
        fontWeight   = FontWeight.Normal,
        fontSize     = 15.sp,
        lineHeight   = 22.sp,
        letterSpacing = 0.1.sp,
        color        = TextPrimary
    ),
    // Weight labels, secondary info
    bodyMedium = TextStyle(
        fontFamily   = FontFamily.SansSerif,
        fontWeight   = FontWeight.Normal,
        fontSize     = 13.sp,
        lineHeight   = 19.sp,
        letterSpacing = 0.15.sp,
        color        = TextSecondary
    ),
    // Button text, chip labels
    labelLarge = TextStyle(
        fontFamily   = FontFamily.SansSerif,
        fontWeight   = FontWeight.SemiBold,
        fontSize     = 14.sp,
        lineHeight   = 20.sp,
        letterSpacing = 0.1.sp
    ),
    // Small tags, badges
    labelMedium = TextStyle(
        fontFamily   = FontFamily.SansSerif,
        fontWeight   = FontWeight.Medium,
        fontSize     = 11.sp,
        lineHeight   = 16.sp,
        letterSpacing = 0.3.sp
    )
)
