package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightColors = lightColorScheme(
    primary = RoyalIndigo,
    onPrimary = OnRoyalIndigo,
    primaryContainer = IndigoContainer,
    onPrimaryContainer = OnIndigoContainer,
    secondary = MarigoldSaffron,
    onSecondary = OnMarigoldSaffron,
    secondaryContainer = SaffronContainer,
    onSecondaryContainer = OnSaffronContainer,
    tertiary = BotanicalTeal,
    onTertiary = OnBotanicalTeal,
    tertiaryContainer = TealContainer,
    onTertiaryContainer = OnTealContainer,
    background = IvoryBackground,
    onBackground = InkCharcoal,
    surface = IvorySurface,
    onSurface = InkCharcoal,
    surfaceVariant = IvorySurfaceVariant,
    onSurfaceVariant = InkMuted,
    surfaceContainerLowest = IvorySurface,
    surfaceContainerLow = IvorySurfaceContainerLow,
    surfaceContainer = IvorySurfaceVariant,
    surfaceContainerHigh = IvorySurfaceContainerHigh,
    surfaceContainerHighest = StoneOutline,
    outline = StoneOutline,
    outlineVariant = StoneOutlineVariant,
    error = WarmError,
    onError = OnWarmError,
    errorContainer = WarmErrorContainer,
    onErrorContainer = OnWarmErrorContainer
)

private val DarkColors = darkColorScheme(
    primary = DarkIndigoPrimary,
    onPrimary = OnDarkIndigoPrimary,
    primaryContainer = DarkIndigoContainer,
    onPrimaryContainer = OnDarkIndigoContainer,
    secondary = DarkSaffronSecondary,
    onSecondary = OnDarkSaffronSecondary,
    secondaryContainer = DarkSaffronContainer,
    onSecondaryContainer = OnDarkSaffronContainer,
    tertiary = DarkTealTertiary,
    onTertiary = OnDarkTealTertiary,
    tertiaryContainer = DarkTealContainer,
    onTertiaryContainer = OnDarkTealContainer,
    background = MidnightBackground,
    onBackground = CreamOnDark,
    surface = MidnightSurface,
    onSurface = CreamOnDark,
    surfaceVariant = MidnightSurfaceVariant,
    onSurfaceVariant = MutedOnDark,
    surfaceContainerLowest = MidnightBackground,
    surfaceContainerLow = MidnightSurfaceContainerLow,
    surfaceContainer = MidnightSurface,
    surfaceContainerHigh = MidnightSurfaceContainerHigh,
    surfaceContainerHighest = DarkOutline,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
    error = DarkError,
    onError = OnDarkError,
    errorContainer = DarkErrorContainer,
    onErrorContainer = OnDarkErrorContainer
)

private val E5mShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun E5mTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colorScheme,
        typography = E5mTypography,
        shapes = E5mShapes,
        content = content
    )
}
