package com.tuntunlin.automoviesrecap.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val Gold = Color(0xFFD4AF37)
private val Panel = Color(0xFF17140D)

private val Colors = darkColorScheme(
    primary = Gold,
    onPrimary = Color.Black,
    secondaryContainer = Color(0xFF4A3D12),
    onSecondaryContainer = Color(0xFFFFE9A6),
    background = Color.Black,
    onBackground = Color(0xFFF5EFDC),
    surface = Color.Black,
    onSurface = Color(0xFFF5EFDC),
    surfaceVariant = Panel,
    onSurfaceVariant = Color(0xFFCBBF9C),
    surfaceContainer = Panel,
    surfaceContainerHighest = Panel,
    outline = Color(0xFF7A6730)
)

val LocalBurmese = staticCompositionLocalOf { true }

@Composable
fun tr(en: String, my: String): String = if (LocalBurmese.current) my else en

@Composable
fun GoldTheme(content: @Composable () -> Unit) =
    MaterialTheme(colorScheme = Colors, content = content)
