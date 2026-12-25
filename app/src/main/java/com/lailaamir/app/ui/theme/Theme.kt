package com.lailaamir.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class AppColors(
    val background: Color = Color(0xFF0D0F14),
    val surface: Color = Color(0xFF161922),
    val surfaceVariant: Color = Color(0xFF202533),
    val primary: Color = Color(0xFF7C5CFF),
    val secondary: Color = Color(0xFF2DD4BF),
    val textPrimary: Color = Color(0xFFF3F4F6),
    val textSecondary: Color = Color(0xFF9CA3AF),
    val border: Color = Color(0xFF2E3548),
)

val LocalAppColors = staticCompositionLocalOf { AppColors() }

enum class Persona(val displayName: String) {
    LAILA("Laila"),
    AMIR("Amir"),
    ASSISTANT("Assistant"),
}

private val DarkScheme = darkColorScheme(
    primary = Color(0xFF7C5CFF),
    secondary = Color(0xFF2DD4BF),
    background = Color(0xFF0D0F14),
    surface = Color(0xFF161922),
)

@Composable
fun LailaAmirTheme(
    persona: Persona = Persona.LAILA,
    content: @Composable () -> Unit,
) {
    val palette = when (persona) {
        Persona.LAILA -> AppColors(primary = Color(0xFFEC4899), secondary = Color(0xFFA855F7))
        Persona.AMIR -> AppColors(primary = Color(0xFF3B82F6), secondary = Color(0xFF2DD4BF))
        Persona.ASSISTANT -> AppColors()
    }
    CompositionLocalProvider(LocalAppColors provides palette) {
        MaterialTheme(colorScheme = DarkScheme, content = content)
    }
}
