package com.minishop.app

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

val Teal = Color(0xFF0E7A6D)
val TealDark = Color(0xFF0F4C45)
val Amber = Color(0xFFF59E0B)
val Mint = Color(0xFFCCFBEF)
val AppBg = Color(0xFFF1F5F4)

@Composable
fun MiniShopTheme(content: @Composable () -> Unit) = MaterialTheme(
    colorScheme = lightColorScheme(
        primary = Teal, secondary = Amber, background = AppBg, surface = Color.White,
        onBackground = Color(0xFF0F2E2A), onSurface = Color(0xFF0F2E2A), outline = Color(0xFFD5DEDC)
    ),
    shapes = Shapes(small = RoundedCornerShape(14.dp), medium = RoundedCornerShape(18.dp)),
    content = content
)
