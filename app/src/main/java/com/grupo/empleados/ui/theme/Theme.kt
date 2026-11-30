package com.grupo.empleados.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Oscuro = darkColorScheme(
    primary = AzulClaro,
    onPrimary = Azul,
    primaryContainer = Color(0xFF2B4170),
    onPrimaryContainer = Color(0xFFDCE6FF),
    secondary = NaranjaClaro,
    secondaryContainer = Color(0xFF6B2D05),
    onSecondaryContainer = Color(0xFFFFDBC8),
    background = Color(0xFF10141F),
    surface = Color(0xFF10141F),
    surfaceContainerLow = Color(0xFF1B2130),
    surfaceContainerHigh = Color(0xFF242B3C)
)

private val Claro = lightColorScheme(
    primary = Azul,
    primaryContainer = Color(0xFFDCE6FF),
    onPrimaryContainer = Azul,
    secondary = Naranja,
    secondaryContainer = Color(0xFFFFE3D3),
    onSecondaryContainer = Color(0xFF6B2D05),
    background = Color(0xFFF4F6FB),
    surface = Color(0xFFF4F6FB),
    surfaceContainerLow = Color.White,
    surfaceContainerHigh = Color.White
)

@Composable
fun EmpleadosTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) Oscuro else Claro,
        typography = Typography,
        content = content
    )
}
