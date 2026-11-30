package com.grupo.empleados.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val Oscuro = darkColorScheme(primary = AzulClaro, secondary = NaranjaClaro)
private val Claro = lightColorScheme(primary = Azul, secondary = Naranja)

@Composable
fun EmpleadosTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) Oscuro else Claro,
        typography = Typography,
        content = content
    )
}
