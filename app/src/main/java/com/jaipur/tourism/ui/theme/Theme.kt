package com.jaipur.tourism.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val JaipurLightColorScheme = lightColorScheme(
    primary          = PinkPrimary,
    onPrimary        = SurfaceWhite,
    primaryContainer = PinkLight,
    onPrimaryContainer = DeepRose,
    secondary        = GoldAccent,
    onSecondary      = SurfaceWhite,
    secondaryContainer = GoldLight,
    onSecondaryContainer = TextDark,
    tertiary         = DeepRose,
    onTertiary       = SurfaceWhite,
    background       = CreamBackground,
    onBackground     = TextDark,
    surface          = SurfaceWhite,
    onSurface        = TextDark,
    surfaceVariant   = CreamDark,
    onSurfaceVariant = TextMuted,
    error            = ErrorRed,
    onError          = SurfaceWhite,
    outline          = PinkPrimary.copy(alpha = 0.3f),
)

@Composable
fun JaipurTourismTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = JaipurLightColorScheme,
        typography  = JaipurTypography,
        content     = content
    )
}
