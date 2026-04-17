package com.assignment.komorebifit.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Colors matching Figma design
val BackgroundDark = Color(0xFF0D0D0D)
val SurfaceDark = Color(0xFF1A1A1A)
val CardDark = Color(0xFF222222)
val AccentGold = Color(0xFFD4A843)
val AccentGoldLight = Color(0xFFE8C062)
val TextPrimary = Color(0xFFFFFFFF)
val TextSecondary = Color(0xFFAAAAAA)
val TextMuted = Color(0xFF666666)
val ButtonWhite = Color(0xFFFFFFFF)
val TabSelected = Color(0xFF1A1A1A)
val DividerColor = Color(0xFF333333)
val SearchBg = Color(0xFF1E1E1E)

private val DarkColorScheme = darkColorScheme(
    primary = AccentGold,
    secondary = AccentGoldLight,
    background = BackgroundDark,
    surface = SurfaceDark,
    onPrimary = BackgroundDark,
    onSecondary = BackgroundDark,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
)

@Composable
fun KomorebiTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        content = content
    )
}