package com.nursingassistant.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(30f, 20f, 94f)),
    secondary = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(30f, 20f, 88f)),
    background = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(0f, 0f, 98f)),
    surface = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(0f, 0f, 100f)),
    onPrimary = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(20f, 80f, 30f)),
    onSecondary = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(20f, 80f, 30f)),
    onBackground = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(20f, 80f, 25f)),
    onSurface = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(20f, 80f, 25f)),
)

private val DarkColorScheme = darkColorScheme(
    primary = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(30f, 30f, 60f)),
    secondary = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(30f, 30f, 55f)),
    background = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(20f, 10f, 10f)),
    surface = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(20f, 10f, 15f)),
    onPrimary = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(0f, 0f, 95f)),
    onSecondary = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(0f, 0f, 95f)),
    onBackground = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(0f, 0f, 80f)),
    onSurface = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(0f, 0f, 80f)),
)

@Composable
fun Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = androidx.compose.material3.Typography(),
        content = content
    )
}