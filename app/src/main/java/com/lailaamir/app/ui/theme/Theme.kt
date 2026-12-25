package com.lailaamir.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val ObsidianBlack = androidx.compose.ui.graphics.Color(0xFF0D0F14)
val CardDark = androidx.compose.ui.graphics.Color(0xFF161922)
val ElevatedDark = androidx.compose.ui.graphics.Color(0xFF202533)
val BorderSubtle = androidx.compose.ui.graphics.Color(0xFF2E3548)
val TextPrimary = androidx.compose.ui.graphics.Color(0xFFF3F4F6)
val TextSecondary = androidx.compose.ui.graphics.Color(0xFF9CA3AF)
val LailaPrimary = androidx.compose.ui.graphics.Color(0xFFEC4899)
val AmirPrimary = androidx.compose.ui.graphics.Color(0xFF3B82F6)
val LailaGlow = androidx.compose.ui.graphics.Color(0xFFA855F7)
val AmirGlow = androidx.compose.ui.graphics.Color(0xFF2DD4BF)

data class AppColors(
    val background: Color = ObsidianBlack,
    val surface: Color = CardDark,
    val surfaceVariant: Color = ElevatedDark,
    val primary: Color = LailaPrimary,
    val secondary: Color = AmirGlow,
    val textPrimary: Color = TextPrimary,
    val textSecondary: Color = TextSecondary,
    val border: Color = BorderSubtle,
)

val LocalAppColors = staticCompositionLocalOf { AppColors() }

enum class Persona(val displayName: String) {
    LAILA("Laila"),
    AMIR("Amir"),
    ASSISTANT("Assistant"),
}

private val DarkScheme = darkColorScheme(
    primary = LailaPrimary,
    secondary = AmirGlow,
    background = ObsidianBlack,
    surface = CardDark,
)

@Composable
fun LailaAmirTheme(
    persona: Persona = Persona.LAILA,
    content: @Composable () -> Unit,
) {
    val palette = when (persona) {
        Persona.LAILA -> AppColors(primary = LailaPrimary, secondary = LailaGlow)
        Persona.AMIR -> AppColors(primary = AmirPrimary, secondary = AmirGlow)
        Persona.ASSISTANT -> AppColors()
    }
    CompositionLocalProvider(LocalAppColors provides palette) {
        MaterialTheme(colorScheme = DarkScheme, content = content)
    }
}
