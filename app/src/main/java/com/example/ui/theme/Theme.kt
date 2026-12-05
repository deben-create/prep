package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

val LocalExamPalette = staticCompositionLocalOf { PaperModePalette }

@Composable
fun OdishaExamTheme(
    themeMode: AppThemeMode = AppThemeMode.PAPER_MODE,
    content: @Composable () -> Unit
) {
    val palette = when (themeMode) {
        AppThemeMode.PAPER_MODE -> PaperModePalette
        AppThemeMode.DARK_SLATE -> DarkSlatePalette
        AppThemeMode.EXAM_BLUE -> ExamBluePalette
    }

    val colorScheme = if (themeMode == AppThemeMode.DARK_SLATE) {
        darkColorScheme(
            primary = palette.primaryBlue,
            onPrimary = palette.onPrimary,
            secondary = palette.primaryBlueLight,
            primaryContainer = palette.navIndicatorBg,
            onPrimaryContainer = palette.onNavIndicator,
            secondaryContainer = palette.bannerContainer,
            onSecondaryContainer = palette.onBannerContainer,
            background = palette.backgroundTop,
            surface = palette.cardSurface,
            onBackground = palette.textPrimary,
            onSurface = palette.textPrimary,
            onSurfaceVariant = palette.textSecondary,
            surfaceVariant = palette.cardSecondarySurface,
            outline = palette.cardBorderStrong,
            outlineVariant = palette.cardBorder
        )
    } else {
        lightColorScheme(
            primary = palette.primaryBlue,
            onPrimary = palette.onPrimary,
            secondary = palette.primaryBlueLight,
            primaryContainer = palette.navIndicatorBg,
            onPrimaryContainer = palette.onNavIndicator,
            secondaryContainer = palette.bannerContainer,
            onSecondaryContainer = palette.onBannerContainer,
            background = palette.backgroundTop,
            surface = palette.cardSurface,
            onBackground = palette.textPrimary,
            onSurface = palette.textPrimary,
            onSurfaceVariant = palette.textSecondary,
            surfaceVariant = palette.cardSecondarySurface,
            outline = palette.cardBorderStrong,
            outlineVariant = palette.cardBorder
        )
    }

    CompositionLocalProvider(LocalExamPalette provides palette) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = buildExamTypography(isPaperMode = themeMode == AppThemeMode.PAPER_MODE),
            content = content
        )
    }
}
