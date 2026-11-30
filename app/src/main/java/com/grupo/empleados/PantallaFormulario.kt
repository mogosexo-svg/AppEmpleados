package com.grupo.empleados

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun PantallaFormulario(
    inicial: Empleado,
    empleados: List<Empleado>,
    onGuardar: (Empleado) -> Unit,
    onVolver: () -> Unit
) {
    var nombres by rememberSaveable { mutableStateOf(inicial.nombres) }
    var apellidos by rememberSaveable { mutableStateOf(inicial.apellidos) }
    var cedula by rememberSaveable { mutableStateOf(inicial.cedula) }
    var cargo by rememberSaveable { mutableStateOf(inicial.cargo) }
    var departamento by rememberSaveable { mutableStateOf(inicial.departamento) }
    var correo by rememberSaveable { mutableStateOf(inicial.correo) }
    var telefono by rememberSaveable { mutableStateOf(inicial.telefono) }
    var salario by rememberSaveable { mutableStateOf(inicial.salario) }
    var fecha by rememberSaveable { mutableStateOf(inicial.fechaIngreso) }
    var intento by rememberSaveable { mutableStateOf(false) }
    var guardado by rememberSaveable { mutableStateOf(false) }

    val empleado = Empleado(
        inicial.id, nombres.trim(), apellidos.trim(), cedula, cargo.trim(), departamento,
        correo.trim(), telefono, salario.trim(), fecha.trim()
    )
    val errores = validar(empleado, empleados)
    val mostrados = if (intento && !guardado) errores else emptyMap()

    Scaffold(
        topBar = { Barra(if (inicial.id == 0) "Nuevo empleado" else "Editar empleado", onVolver) }
    ) { espacio ->
        Column(
            Modifier.fillMaxSize().padding(espacio).imePadding()
                .verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Seccion("Datos personales") {
                Campo("Nombres", nombres, mostrados["nombres"]) { nombres = it }
                Campo("Apellidos", apellidos, mostrados["apellidos"]) { apellidos = it }
                Campo("Cédula", cedula, mostrados["cedula"], KeyboardType.Number) { cedula = it }
                Campo("Correo", correo, mostrados["correo"], KeyboardType.Email) { correo = it }
                Campo("Teléfono", telefono, mostrados["telefono"], KeyboardType.Phone) { telefono = it }
            }
            Seccion("Datos laborales") {
                Campo("Cargo", cargo, mostrados["cargo"]) { cargo = it }
                Text("Departamento")
                Row(
                    Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    departamentos.forEach { opcion ->
                        FilterChip(
                            selected = departamento == opcion,
                            onClick = { departamento = opcion },
                            label = { Text(opcion) }
                        )
                    }
                }
                mostrados["departamento"]?.let { Text(it, color = MaterialTheme.colorScheme.error) }
                Campo("Salario", salario, mostrados["salario"], KeyboardType.Decimal) { salario = it }
                Campo("Fecha de ingreso (dd/mm/aaaa)", fecha, mostrados["fecha"]) { fecha = it }
            }
            Button(
                onClick = {
                    intento = true
                    if (errores.isEmpty() && !guardado) {
                        guardado = true
                        onGuardar(empleado)
                    }
                },
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) { Text("Guardar") }
        }
    }
}
