package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = SaffronPrimary,
    onPrimary = OnSaffron,
    primaryContainer = SaffronContainer,
    onPrimaryContainer = OnSaffronContainer,
    secondary = PeacockTeal,
    onSecondary = OnSaffron,
    secondaryContainer = PeacockLight,
    onSecondaryContainer = OnPeacockContainer,
    tertiary = MarigoldGold,
    onTertiary = InkCharcoal,
    tertiaryContainer = MarigoldContainer,
    onTertiaryContainer = OnMarigoldContainer,
    background = CreamPaper,
    onBackground = InkCharcoal,
    surface = WarmButtercup,
    onSurface = InkCharcoal,
    surfaceVariant = SoftPeachCard,
    onSurfaceVariant = InkMuted,
    outline = WarmOutline
)

private val DarkColorScheme = darkColorScheme(
    primary = SaffronBright,
    onPrimary = NightPaper,
    primaryContainer = OnSaffronContainer,
    onPrimaryContainer = SaffronContainer,
    secondary = PeacockLight,
    onSecondary = NightPaper,
    secondaryContainer = OnPeacockContainer,
    onSecondaryContainer = PeacockLight,
    tertiary = MarigoldGold,
    onTertiary = NightPaper,
    background = NightPaper,
    onBackground = NightText,
    surface = NightSurface,
    onSurface = NightText,
    surfaceVariant = NightCard,
    onSurfaceVariant = NightTextMuted,
    outline = NightCard
)

val ProthomShikkhaShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(36.dp)
)

@Composable
fun ProthomShikkhaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = ProthomShikkhaTypography,
        shapes = ProthomShikkhaShapes,
        content = content
    )
}
