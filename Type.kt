package com.notecraft.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Tip: Replace FontFamily.SansSerif with your bundled Plus Jakarta Sans font family in res/font/
val NoteCraftFontFamily = FontFamily.SansSerif

val NoteCraftTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = NoteCraftFontFamily,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 36.sp,
        lineHeight = 42.sp,
        letterSpacing = (-0.5).sp,
        color = TealDark
    ),
    headlineLarge = TextStyle(
        fontFamily = NoteCraftFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 26.sp,
        lineHeight = 32.sp,
        letterSpacing = (-0.3).sp,
        color = InkDark
    ),
    headlineSmall = TextStyle(
        fontFamily = NoteCraftFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 26.sp,
        color = InkDark
    ),
    titleLarge = TextStyle(
        fontFamily = NoteCraftFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        lineHeight = 24.sp,
        color = InkDark
    ),
    titleMedium = TextStyle(
        fontFamily = NoteCraftFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 15.sp,
        lineHeight = 20.sp,
        color = InkDark
    ),
    bodyLarge = TextStyle(
        fontFamily = NoteCraftFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 22.sp,
        color = InkDark
    ),
    bodyMedium = TextStyle(
        fontFamily = NoteCraftFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 19.sp,
        color = InkMuted
    ),
    labelLarge = TextStyle(
        fontFamily = NoteCraftFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp
    ),
    labelSmall = TextStyle(
        fontFamily = NoteCraftFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 14.sp,
        color = InkMuted
    )
)
