package com.grupo.empleados

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Barra(titulo: String, onVolver: (() -> Unit)? = null) {
    val colores = MaterialTheme.colorScheme
    TopAppBar(
        title = { Text(titulo, fontWeight = FontWeight.Bold) },
        navigationIcon = {
            if (onVolver != null) {
                TextButton(onClick = onVolver) { Text("Volver", color = colores.onPrimary) }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = colores.primary,
            titleContentColor = colores.onPrimary
        )
    )
}

@Composable
fun Campo(
    etiqueta: String,
    valor: String,
    error: String?,
    teclado: KeyboardType = KeyboardType.Text,
    onCambio: (String) -> Unit
) {
    OutlinedTextField(
        value = valor,
        onValueChange = onCambio,
        label = { Text(etiqueta) },
        isError = error != null,
        supportingText = error?.let { { Text(it) } },
        singleLine = true,
        shape = RoundedCornerShape(14.dp),
        keyboardOptions = KeyboardOptions(keyboardType = teclado, imeAction = ImeAction.Next),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun DialogoEliminar(nombre: String, onConfirmar: () -> Unit, onCancelar: () -> Unit) {
    AlertDialog(
        onDismissRequest = onCancelar,
        title = { Text("Eliminar empleado") },
        text = { Text("¿Desea eliminar a $nombre?") },
        confirmButton = { TextButton(onClick = onConfirmar) { Text("Sí, eliminar") } },
        dismissButton = { TextButton(onClick = onCancelar) { Text("Cancelar") } }
    )
}

fun colorDepartamento(departamento: String) = when (departamento) {
    "Ventas" -> Color(0xFFB84700)
    "Sistemas" -> Color(0xFF2456C7)
    "Finanzas" -> Color(0xFF1B7F4B)
    else -> Color(0xFF7A3FA0)
}

@Composable
fun Avatar(empleado: Empleado, tamano: Dp = 48.dp) {
    Box(
        Modifier.size(tamano).clip(CircleShape).background(colorDepartamento(empleado.departamento)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            "${empleado.nombres.take(1)}${empleado.apellidos.take(1)}".uppercase(),
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = (tamano.value / 2.8f).sp
        )
    }
}

@Composable
fun Etiqueta(departamento: String) {
    Text(
        departamento,
        color = Color.White,
        style = MaterialTheme.typography.labelMedium,
        modifier = Modifier.clip(CircleShape).background(colorDepartamento(departamento))
            .padding(horizontal = 10.dp, vertical = 3.dp)
    )
}

@Composable
fun Seccion(titulo: String, contenido: @Composable ColumnScope.() -> Unit) {
    ElevatedCard(Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                titulo,
                color = MaterialTheme.colorScheme.secondary,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium
            )
            contenido()
        }
    }
}

@Composable
fun Dato(etiqueta: String, valor: String) {
    Column {
        Text(etiqueta, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(valor, style = MaterialTheme.typography.bodyLarge)
    }
}
