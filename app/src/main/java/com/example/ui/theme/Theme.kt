package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val CyberDarkColorScheme = darkColorScheme(
    primary = NeonGreen,
    onPrimary = CyberBlack,
    primaryContainer = NeonGreenContainer,
    onPrimaryContainer = NeonGreen,
    secondary = ElectricBlue,
    onSecondary = CyberBlack,
    secondaryContainer = ElectricBlueContainer,
    onSecondaryContainer = ElectricBlue,
    tertiary = CyberAmber,
    onTertiary = CyberBlack,
    tertiaryContainer = CyberAmberContainer,
    onTertiaryContainer = CyberAmber,
    background = CyberBlack,
    onBackground = TextPrimaryDark,
    surface = CyberSurface,
    onSurface = TextPrimaryDark,
    surfaceVariant = CyberSurfaceElevated,
    onSurfaceVariant = TextSecondaryDark,
    surfaceContainer = CyberSurface,
    surfaceContainerHigh = CyberSurfaceElevated,
    surfaceContainerHighest = CyberSurfaceBright,
    outline = CyberBorder,
    outlineVariant = CyberBorder,
    error = CyberCrimson,
    onError = Color.White,
    errorContainer = CyberCrimsonContainer,
    onErrorContainer = CyberCrimson
)

private val CyberLightColorScheme = lightColorScheme(
    primary = LightPrimaryGreen,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD5F7E6),
    onPrimaryContainer = Color(0xFF00381E),
    secondary = LightSecondaryBlue,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD2F1FC),
    onSecondaryContainer = Color(0xFF003447),
    tertiary = Color(0xFFB26A00),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFFE6BF),
    onTertiaryContainer = Color(0xFF422300),
    background = LightBackground,
    onBackground = TextPrimaryLight,
    surface = LightSurface,
    onSurface = TextPrimaryLight,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = TextSecondaryLight,
    surfaceContainer = LightSurface,
    surfaceContainerHigh = LightSurfaceVariant,
    outline = Color(0xFFC2D4DE),
    error = Color(0xFFBA1A3A),
    onError = Color.White,
    errorContainer = Color(0xFFFFD9DF),
    onErrorContainer = Color(0xFF69001A)
)

val CyberShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun CyberSurakshaTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) CyberDarkColorScheme else CyberLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = CyberTypography,
        shapes = CyberShapes,
        content = content
    )
}
