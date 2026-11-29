package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.dp
import com.example.data.model.SeasonId

val LocalSeasonPalette = staticCompositionLocalOf { SeasonPalettes.SummerLight }

val WordCraftShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun WordCraftTheme(
    seasonId: SeasonId = SeasonId.SUMMER,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val seasonPalette = SeasonPalettes.forSeason(seasonId, darkTheme)

    val colorScheme = if (darkTheme) {
        darkColorScheme(
            primary = seasonPalette.primary,
            onPrimary = seasonPalette.onPrimary,
            primaryContainer = seasonPalette.primaryContainer,
            onPrimaryContainer = seasonPalette.onPrimaryContainer,
            secondary = seasonPalette.secondary,
            onSecondary = seasonPalette.onSecondary,
            secondaryContainer = seasonPalette.secondaryContainer,
            onSecondaryContainer = seasonPalette.onSecondaryContainer,
            background = TwilightDark,
            onBackground = IvoryInk,
            surface = TwilightDark,
            onSurface = IvoryInk,
            surfaceVariant = TwilightSurface,
            onSurfaceVariant = MistMuted,
            surfaceContainerLowest = TwilightDark,
            surfaceContainerLow = TwilightSurface,
            surfaceContainer = TwilightSurface,
            surfaceContainerHigh = TwilightSurfaceHigh,
            outline = DividerTwilight,
            outlineVariant = DividerTwilight,
            error = ErrorTerracotta,
            errorContainer = ErrorTerracottaContainer
        )
    } else {
        lightColorScheme(
            primary = seasonPalette.primary,
            onPrimary = seasonPalette.onPrimary,
            primaryContainer = seasonPalette.primaryContainer,
            onPrimaryContainer = seasonPalette.onPrimaryContainer,
            secondary = seasonPalette.secondary,
            onSecondary = seasonPalette.onSecondary,
            secondaryContainer = seasonPalette.secondaryContainer,
            onSecondaryContainer = seasonPalette.onSecondaryContainer,
            background = ParchmentLight,
            onBackground = CharcoalInk,
            surface = ParchmentLight,
            onSurface = CharcoalInk,
            surfaceVariant = LinenSurface,
            onSurfaceVariant = SlateMuted,
            surfaceContainerLowest = ParchmentLight,
            surfaceContainerLow = LinenSurface,
            surfaceContainer = LinenSurface,
            surfaceContainerHigh = LinenSurfaceHigh,
            outline = DividerSand,
            outlineVariant = DividerSand,
            error = ErrorTerracotta,
            errorContainer = ErrorTerracottaContainer
        )
    }

    CompositionLocalProvider(LocalSeasonPalette provides seasonPalette) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = WordCraftTypography,
            shapes = WordCraftShapes,
            content = content
        )
    }
}
