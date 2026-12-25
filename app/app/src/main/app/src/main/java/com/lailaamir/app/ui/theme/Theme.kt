package com.lailaamir.app.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

enum class Persona {
    LAILA,
    AMIR
}

object AppColors {
    val ObsidianBlack = Color(0xFF07070A)
    val CardDark = Color(0xFF121218)
    val ElevatedDark = Color(0xFF1B1B24)
    val BorderSubtle = Color(0xFF2B2B38)
    val TextPrimary = Color(0xFFF6F6FA)
    val TextSecondary = Color(0xFFA6A6B5)

    // Laila: Black & Crimson Red
    val LailaPrimary = Color(0xFFE11D48)
    val LailaSecondary = Color(0xFF9F1239)
    val LailaGlow = Color(0xFFFF4D6D)

    // Amir: Black & Electric Blue
    val AmirPrimary = Color(0xFF2563EB)
    val AmirSecondary = Color(0xFF1D4ED8)
    val AmirGlow = Color(0xFF60A5FA)
}

private val LailaColorScheme: ColorScheme = darkColorScheme(
    primary = AppColors.LailaPrimary,
    onPrimary = Color.White,
    primaryContainer = AppColors.LailaSecondary,
    onPrimaryContainer = Color.White,
    secondary = AppColors.LailaGlow,
    background = AppColors.ObsidianBlack,
    onBackground = AppColors.TextPrimary,
    surface = AppColors.CardDark,
    onSurface = AppColors.TextPrimary,
    surfaceVariant = AppColors.ElevatedDark,
    onSurfaceVariant = AppColors.TextSecondary,
    outline = AppColors.BorderSubtle
)

private val AmirColorScheme: ColorScheme = darkColorScheme(
    primary = AppColors.AmirPrimary,
    onPrimary = Color.White,
    primaryContainer = AppColors.AmirSecondary,
    onPrimaryContainer = Color.White,
    secondary = AppColors.AmirGlow,
    background = AppColors.ObsidianBlack,
    onBackground = AppColors.TextPrimary,
    surface = AppColors.CardDark,
    onSurface = AppColors.TextPrimary,
    surfaceVariant = AppColors.ElevatedDark,
    onSurfaceVariant = AppColors.TextSecondary,
    outline = AppColors.BorderSubtle
)

private val AppTypography = Typography(
    headlineMedium = TextStyle(fontSize = 24.sp, fontWeight = FontWeight.Bold),
    titleMedium = TextStyle(fontSize = 17.sp, fontWeight = FontWeight.SemiBold),
    bodyMedium = TextStyle(fontSize = 15.sp, lineHeight = 22.sp),
    labelSmall = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Medium)
)

@Composable
fun LailaAmirTheme(
    persona: Persona,
    content: @Composable () -> Unit
) {
    val scheme = when (persona) {
        Persona.LAILA -> LailaColorScheme
        Persona.AMIR -> AmirColorScheme
    }
    MaterialTheme(
        colorScheme = scheme,
        typography = AppTypography,
        content = content
    )
}
