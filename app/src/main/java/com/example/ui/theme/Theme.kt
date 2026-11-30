package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColors = lightColorScheme(
    primary = TealDeep,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD0EDF7),
    onPrimaryContainer = Color(0xFF042A3B),
    secondary = TealBright,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE0F7FA),
    onSecondaryContainer = Color(0xFF064E63),
    tertiary = AmberWarm,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFEF3C7),
    onTertiaryContainer = Color(0xFF78350F),
    background = CanvasIvory,
    onBackground = InkPrimaryLight,
    surface = SurfaceWhite,
    onSurface = InkPrimaryLight,
    surfaceVariant = SurfaceTonalLight,
    onSurfaceVariant = InkSecondaryLight,
    outline = OutlineLight,
    outlineVariant = Color(0xFFE2E8F0)
)

private val DarkColors = darkColorScheme(
    primary = CyanElectric,
    onPrimary = Color(0xFF042A3B),
    primaryContainer = TealDeep,
    onPrimaryContainer = Color(0xFFD0EDF7),
    secondary = Color(0xFF38BDF8),
    onSecondary = Color(0xFF06324A),
    secondaryContainer = Color(0xFF0F3B52),
    onSecondaryContainer = Color(0xFFBAE6FD),
    tertiary = Color(0xFFFBBF24),
    onTertiary = Color(0xFF451A03),
    tertiaryContainer = Color(0xFF78350F),
    onTertiaryContainer = Color(0xFFFEF3C7),
    background = CanvasMidnight,
    onBackground = InkPrimaryDark,
    surface = SurfaceDarkCard,
    onSurface = InkPrimaryDark,
    surfaceVariant = SurfaceTonalDark,
    onSurfaceVariant = InkSecondaryDark,
    outline = OutlineDark,
    outlineVariant = Color(0xFF1E293B)
)

val CareerPathShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun CareerPathTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colorScheme,
        typography = CareerPathTypography,
        shapes = CareerPathShapes,
        content = content
    )
}
