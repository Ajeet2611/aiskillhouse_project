package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class QuickResolveExtendedColors(
    val primarySubtle: Color,
    val primaryBorder: Color,
    val primaryDeep: Color,
    val statusResolvedBg: Color,
    val statusResolvedText: Color,
    val secondarySoftBg: Color,
    val errorSoftBg: Color,
    val cardBorder: Color,
    val metadataBg: Color
)

val LightExtendedColors = QuickResolveExtendedColors(
    primarySubtle = CobaltPrimarySubtle,
    primaryBorder = CobaltPrimaryFixed,
    primaryDeep = CobaltPrimaryDeep,
    statusResolvedBg = StatusResolvedBg,
    statusResolvedText = StatusResolvedText,
    secondarySoftBg = EmeraldSecondaryFixed.copy(alpha = 0.40f),
    errorSoftBg = ErrorContainerLight.copy(alpha = 0.45f),
    cardBorder = Color(0xFFE2E8F0),
    metadataBg = Color(0xFFF0F7FF)
)

val DarkExtendedColors = QuickResolveExtendedColors(
    primarySubtle = Color(0xFF172554),
    primaryBorder = Color(0xFF1E3A8A),
    primaryDeep = Color(0xFF3B82F6),
    statusResolvedBg = Color(0xFF064E3B),
    statusResolvedText = Color(0xFF34D399),
    secondarySoftBg = Color(0xFF064E3B).copy(alpha = 0.55f),
    errorSoftBg = Color(0xFF7F1D1D).copy(alpha = 0.45f),
    cardBorder = Color(0xFF334155),
    metadataBg = Color(0xFF1E293B)
)

val LocalQuickResolveColors = staticCompositionLocalOf { LightExtendedColors }

private val QuickResolveLightColorScheme = lightColorScheme(
    primary = CobaltPrimary,
    onPrimary = OnPrimaryWhite,
    primaryContainer = CobaltPrimary,
    onPrimaryContainer = OnPrimaryWhite,
    secondary = EmeraldSecondary,
    onSecondary = OnSecondaryWhite,
    secondaryContainer = EmeraldSecondaryContainer,
    onSecondaryContainer = OnSecondaryContainer,
    tertiary = SlateTertiary,
    onTertiary = OnPrimaryWhite,
    tertiaryContainer = SlateTertiaryContainer,
    onTertiaryContainer = OnTertiaryContainer,
    background = BackgroundLight,
    onBackground = OnSurfaceLight,
    surface = SurfaceLight,
    onSurface = OnSurfaceLight,
    surfaceVariant = SurfaceContainerHighestLight,
    onSurfaceVariant = OnSurfaceVariantLight,
    surfaceContainerLowest = SurfaceContainerLowestLight,
    surfaceContainerLow = SurfaceContainerLowLight,
    surfaceContainer = SurfaceContainerLight,
    surfaceContainerHigh = SurfaceContainerHighLight,
    surfaceContainerHighest = SurfaceContainerHighestLight,
    outline = OutlineLight,
    outlineVariant = OutlineVariantLight,
    error = ErrorLight,
    onError = OnErrorLight,
    errorContainer = ErrorContainerLight,
    onErrorContainer = OnErrorContainerLight,
    inverseSurface = InverseSurfaceLight,
    inverseOnSurface = InverseOnSurfaceLight,
    inversePrimary = CobaltPrimaryFixedDim
)

private val QuickResolveDarkColorScheme = darkColorScheme(
    primary = PrimaryDark,
    onPrimary = Color(0xFF0F172A),
    primaryContainer = PrimaryContainerDark,
    onPrimaryContainer = OnPrimaryWhite,
    secondary = SecondaryDark,
    onSecondary = Color(0xFF002113),
    secondaryContainer = SecondaryContainerDark,
    onSecondaryContainer = OnSecondaryContainerDark,
    tertiary = Color(0xFF38BDF8),
    onTertiary = Color(0xFF001D31),
    background = SurfaceDark,
    onBackground = OnSurfaceDark,
    surface = SurfaceDark,
    onSurface = OnSurfaceDark,
    surfaceVariant = SurfaceContainerHighestDark,
    onSurfaceVariant = OnSurfaceVariantDark,
    surfaceContainerLowest = SurfaceContainerLowestDark,
    surfaceContainerLow = SurfaceContainerLowDark,
    surfaceContainer = SurfaceContainerDark,
    surfaceContainerHigh = SurfaceContainerHighDark,
    surfaceContainerHighest = SurfaceContainerHighestDark,
    outline = OutlineDark,
    outlineVariant = OutlineVariantDark,
    error = Color(0xFFF87171),
    onError = Color(0xFF450A0A),
    errorContainer = Color(0xFF7F1D1D),
    onErrorContainer = Color(0xFFFEE2E2)
)

val QuickResolveShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

@Composable
fun QuickResolveTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) QuickResolveDarkColorScheme else QuickResolveLightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(LocalQuickResolveColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = QuickResolveTypography,
            shapes = QuickResolveShapes,
            content = content
        )
    }
}

object QuickResolveThemeTokens {
    val colors: QuickResolveExtendedColors
        @Composable
        get() = LocalQuickResolveColors.current
}
