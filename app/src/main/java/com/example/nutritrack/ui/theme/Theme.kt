
package com.example.nutritrack.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Warna utama NutriTrack
private val BrandPurple = Color(0xFF7655D9)
private val BrandPurpleDark = Color(0xFF5636B5)
private val BrandGreen = Color(0xFF36A875)

private val AppBackground = Color(0xFFF8F7FC)
private val AppSurface = Color(0xFFFFFFFF)
private val TextPrimary = Color(0xFF242033)
private val TextSecondary = Color(0xFF777487)
private val BorderColor = Color(0xFFEAE7F2)

private val NutriTrackColorScheme = lightColorScheme(
    primary = BrandPurple,
    onPrimary = Color.White,

    secondary = BrandGreen,
    onSecondary = Color.White,

    tertiary = BrandPurpleDark,
    onTertiary = Color.White,

    background = AppBackground,
    onBackground = TextPrimary,

    surface = AppSurface,
    onSurface = TextPrimary,

    surfaceVariant = Color(0xFFF0EDF8),
    onSurfaceVariant = TextSecondary,

    outline = BorderColor
)

@Composable
fun NutriTrackTheme(
    darkTheme: Boolean = false,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = NutriTrackColorScheme,
        typography = Typography,
        content = content
    )
}
