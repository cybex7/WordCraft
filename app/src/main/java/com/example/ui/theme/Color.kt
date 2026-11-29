package com.example.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import com.example.data.model.SeasonId

// Shared Warm Editorial Parchment (Light) & Calm Twilight Slate (Dark)
val ParchmentLight = Color(0xFFFAF7F2)
val LinenSurface = Color(0xFFF2ECE2)
val LinenSurfaceHigh = Color(0xFFE9E0D3)
val CharcoalInk = Color(0xFF1D2421)
val SlateMuted = Color(0xFF5A645F)
val DividerSand = Color(0xFFDCD3C5)

val TwilightDark = Color(0xFF121716)
val TwilightSurface = Color(0xFF1B2220)
val TwilightSurfaceHigh = Color(0xFF252F2C)
val IvoryInk = Color(0xFFF2EFE9)
val MistMuted = Color(0xFFA7B2AC)
val DividerTwilight = Color(0xFF313D39)

// Semantic Feedback Colors
val LearningAmber = Color(0xFFC67E1E)
val LearningAmberContainer = Color(0xFFFCF0DB)
val LearnedSage = Color(0xFF2F6F4F)
val LearnedSageContainer = Color(0xFFE0F2E8)
val ErrorTerracotta = Color(0xFFB83B3B)
val ErrorTerracottaContainer = Color(0xFFFCE8E8)
val SparkGold = Color(0xFFD99B26)

@Immutable
data class SeasonPalette(
    val id: SeasonId,
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val onSecondary: Color,
    val secondaryContainer: Color,
    val onSecondaryContainer: Color,
    val tileSolvedBg: Color,
    val tileSolvedText: Color,
    val wheelLine: Color,
    val wheelNodeSelected: Color,
    val gradientTop: Color,
    val gradientBottom: Color
)

object SeasonPalettes {
    val SpringLight = SeasonPalette(
        id = SeasonId.SPRING,
        primary = Color(0xFFB54962),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFFBE7EC),
        onPrimaryContainer = Color(0xFF4A1322),
        secondary = Color(0xFF426E52),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFE2F0E6),
        onSecondaryContainer = Color(0xFF153220),
        tileSolvedBg = Color(0xFFB54962),
        tileSolvedText = Color(0xFFFFFFFF),
        wheelLine = Color(0xFFB54962),
        wheelNodeSelected = Color(0xFFB54962),
        gradientTop = Color(0xFFFAF5F4),
        gradientBottom = Color(0xFFF2E6E2)
    )

    val SummerLight = SeasonPalette(
        id = SeasonId.SUMMER,
        primary = Color(0xFF166B6F),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFDFF1F1),
        onPrimaryContainer = Color(0xFF0A3437),
        secondary = Color(0xFFB88424),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFF9EED7),
        onSecondaryContainer = Color(0xFF3E2A06),
        tileSolvedBg = Color(0xFF166B6F),
        tileSolvedText = Color(0xFFFFFFFF),
        wheelLine = Color(0xFF166B6F),
        wheelNodeSelected = Color(0xFF166B6F),
        gradientTop = Color(0xFFF4F8F7),
        gradientBottom = Color(0xFFE5EFEA)
    )

    val AutumnLight = SeasonPalette(
        id = SeasonId.AUTUMN,
        primary = Color(0xFFB34F2B),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFFAEAE2),
        onPrimaryContainer = Color(0xFF481808),
        secondary = Color(0xFFC2821B),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFFBF0DA),
        onSecondaryContainer = Color(0xFF422904),
        tileSolvedBg = Color(0xFFB34F2B),
        tileSolvedText = Color(0xFFFFFFFF),
        wheelLine = Color(0xFFB34F2B),
        wheelNodeSelected = Color(0xFFB34F2B),
        gradientTop = Color(0xFFFAF6F1),
        gradientBottom = Color(0xFFF2E6D9)
    )

    val WinterLight = SeasonPalette(
        id = SeasonId.WINTER,
        primary = Color(0xFF2B527A),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFE3EEF8),
        onPrimaryContainer = Color(0xFF0E253D),
        secondary = Color(0xFF55799B),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFE8F0F7),
        onSecondaryContainer = Color(0xFF1B3249),
        tileSolvedBg = Color(0xFF2B527A),
        tileSolvedText = Color(0xFFFFFFFF),
        wheelLine = Color(0xFF2B527A),
        wheelNodeSelected = Color(0xFF2B527A),
        gradientTop = Color(0xFFF4F7FA),
        gradientBottom = Color(0xFFE4ECF4)
    )

    val SpringDark = SpringLight.copy(
        primary = Color(0xFFE37E94),
        onPrimary = Color(0xFF3B0D19),
        primaryContainer = Color(0xFF4B212D),
        onPrimaryContainer = Color(0xFFFFD9E1),
        secondary = Color(0xFF81B993),
        onSecondary = Color(0xFF10301C),
        secondaryContainer = Color(0xFF213C2B),
        onSecondaryContainer = Color(0xFFD6F1DF),
        tileSolvedBg = Color(0xFFCC6078),
        wheelLine = Color(0xFFE37E94),
        wheelNodeSelected = Color(0xFFCC6078),
        gradientTop = Color(0xFF171416),
        gradientBottom = Color(0xFF231A1E)
    )

    val SummerDark = SummerLight.copy(
        primary = Color(0xFF56B7BC),
        onPrimary = Color(0xFF042D30),
        primaryContainer = Color(0xFF153A3D),
        onPrimaryContainer = Color(0xFFCBEFED),
        secondary = Color(0xFFE3B45A),
        onSecondary = Color(0xFF342204),
        secondaryContainer = Color(0xFF3E3015),
        onSecondaryContainer = Color(0xFFFCE8BF),
        tileSolvedBg = Color(0xFF268B90),
        wheelLine = Color(0xFF56B7BC),
        wheelNodeSelected = Color(0xFF268B90),
        gradientTop = Color(0xFF121818),
        gradientBottom = Color(0xFF192625)
    )

    val AutumnDark = AutumnLight.copy(
        primary = Color(0xFFE3835E),
        onPrimary = Color(0xFF3C1406),
        primaryContainer = Color(0xFF4C2415),
        onPrimaryContainer = Color(0xFFFFDDD0),
        secondary = Color(0xFFEAB354),
        onSecondary = Color(0xFF362203),
        secondaryContainer = Color(0xFF423012),
        onSecondaryContainer = Color(0xFFFDE6BE),
        tileSolvedBg = Color(0xFFC9603B),
        wheelLine = Color(0xFFE3835E),
        wheelNodeSelected = Color(0xFFC9603B),
        gradientTop = Color(0xFF181412),
        gradientBottom = Color(0xFF261C17)
    )

    val WinterDark = WinterLight.copy(
        primary = Color(0xFF7CA7D6),
        onPrimary = Color(0xFF0B233B),
        primaryContainer = Color(0xFF1C324B),
        onPrimaryContainer = Color(0xFFD6E8FA),
        secondary = Color(0xFFA2C2E0),
        onSecondary = Color(0xFF152A3F),
        secondaryContainer = Color(0xFF23364A),
        onSecondaryContainer = Color(0xFFDFECF8),
        tileSolvedBg = Color(0xFF3E6C9B),
        wheelLine = Color(0xFF7CA7D6),
        wheelNodeSelected = Color(0xFF3E6C9B),
        gradientTop = Color(0xFF11161C),
        gradientBottom = Color(0xFF1A232E)
    )

    fun forSeason(seasonId: SeasonId, darkTheme: Boolean): SeasonPalette {
        return when (seasonId) {
            SeasonId.SPRING -> if (darkTheme) SpringDark else SpringLight
            SeasonId.SUMMER -> if (darkTheme) SummerDark else SummerLight
            SeasonId.AUTUMN -> if (darkTheme) AutumnDark else AutumnLight
            SeasonId.WINTER -> if (darkTheme) WinterDark else WinterLight
        }
    }
}
