package com.moneyflow.core.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = MoneyGreen,
    onPrimary = Color(0xFF003314),
    primaryContainer = Color(0xFF00522A),
    onPrimaryContainer = Color(0xFF5EFF82),
    secondary = MoneyBlue,
    onSecondary = Color(0xFFFFFFFF),
    background = Color(0xFF0F0F1A),
    onBackground = Color(0xFFE6E1E5),
    surface = Color(0xFF1E1E2E),
    onSurface = Color(0xFFE6E1E5),
    surfaceVariant = Color(0xFF2A2A3C),
    error = Color(0xFFFF5252)
)

private val LightColorScheme = lightColorScheme(
    primary = MoneyGreenDark,
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFB7F5C8),
    onPrimaryContainer = Color(0xFF003314),
    secondary = MoneyBlue,
    onSecondary = Color(0xFFFFFFFF),
    background = Color(0xFFF8F9FA),
    onBackground = Color(0xFF1C1B1F),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1C1B1F),
    surfaceVariant = Color(0xFFF0F4F8),
    error = Color(0xFFB00020)
)

@Composable
fun MoneyFlowTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context)
            else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = MoneyFlowTypography,
        shapes = MoneyFlowShapes,
        content = content
    )
}