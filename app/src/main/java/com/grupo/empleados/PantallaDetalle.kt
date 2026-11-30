package com.grupo.empleados

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun PantallaDetalle(
    empleado: Empleado?,
    onEditar: () -> Unit,
    onEliminar: () -> Unit,
    onVolver: () -> Unit
) {
    var confirmar by remember { mutableStateOf(false) }

    Scaffold(topBar = { Barra("Detalle", onVolver) }) { espacio ->
        Column(
            Modifier.fillMaxSize().padding(espacio).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (empleado == null) {
                Text("No se encontró el empleado.")
            } else {
                Column(
                    Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Avatar(empleado, 96.dp)
                    Text(
                        empleado.nombreCompleto,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(empleado.cargo)
                    Etiqueta(empleado.departamento)
                }
                Seccion("Contacto") {
                    Dato("Correo", empleado.correo)
                    Dato("Teléfono", empleado.telefono)
                }
                Seccion("Datos laborales") {
                    Dato("Cédula", empleado.cedula)
                    Dato("Salario", "$${empleado.salario}")
                    Dato("Fecha de ingreso", empleado.fechaIngreso)
                }
                Button(onClick = onEditar, modifier = Modifier.fillMaxWidth()) { Text("Editar") }
                OutlinedButton(onClick = { confirmar = true }, modifier = Modifier.fillMaxWidth()) {
                    Text("Eliminar", color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }

    if (confirmar && empleado != null) {
        DialogoEliminar(
            nombre = empleado.nombreCompleto,
            onConfirmar = {
                confirmar = false
                onEliminar()
            },
            onCancelar = { confirmar = false }
        )
    }
}
