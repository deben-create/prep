package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R

val PlusJakartaSans = FontFamily(
    Font(R.font.plus_jakarta_sans, FontWeight.Normal),
    Font(R.font.plus_jakarta_sans, FontWeight.Medium),
    Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans, FontWeight.Bold),
    Font(R.font.plus_jakarta_sans, FontWeight.ExtraBold)
)

fun buildExamTypography(isPaperMode: Boolean = true): Typography {
    val defaultType = Typography()
    val family = PlusJakartaSans

    return Typography(
        headlineLarge = defaultType.headlineLarge.copy(
            fontFamily = family,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 28.sp,
            lineHeight = 34.sp,
            letterSpacing = (-0.5).sp
        ),
        headlineMedium = defaultType.headlineMedium.copy(
            fontFamily = family,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            lineHeight = 29.sp,
            letterSpacing = (-0.4).sp
        ),
        headlineSmall = defaultType.headlineSmall.copy(
            fontFamily = family,
            fontWeight = FontWeight.Bold,
            fontSize = 27.sp,
            lineHeight = 29.sp,
            letterSpacing = (-0.5).sp
        ),
        titleLarge = defaultType.titleLarge.copy(
            fontFamily = family,
            fontWeight = FontWeight.Bold,
            fontSize = 21.sp,
            letterSpacing = (-0.35).sp
        ),
        titleMedium = defaultType.titleMedium.copy(
            fontFamily = family,
            fontWeight = FontWeight.Bold,
            fontSize = 17.sp
        ),
        titleSmall = defaultType.titleSmall.copy(
            fontFamily = family,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp
        ),
        bodyLarge = defaultType.bodyLarge.copy(
            fontFamily = family,
            fontWeight = FontWeight.Medium,
            fontSize = 15.sp,
            lineHeight = 22.sp
        ),
        bodyMedium = defaultType.bodyMedium.copy(
            fontFamily = family,
            fontWeight = FontWeight.Medium,
            fontSize = 13.5.sp,
            lineHeight = 19.sp
        ),
        bodySmall = defaultType.bodySmall.copy(
            fontFamily = family,
            fontSize = 13.sp,
            lineHeight = 17.sp
        ),
        labelLarge = defaultType.labelLarge.copy(
            fontFamily = family,
            fontWeight = FontWeight.Bold
        ),
        labelMedium = defaultType.labelMedium.copy(
            fontFamily = family,
            fontWeight = FontWeight.SemiBold
        )
    )
}
