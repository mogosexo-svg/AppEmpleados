package com.grupo.empleados

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Card
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PantallaLista(
    empleados: List<Empleado>,
    avisos: SnackbarHostState,
    onNuevo: () -> Unit,
    onVer: (Int) -> Unit,
    onEditar: (Int) -> Unit,
    onEliminar: (Int) -> Unit
) {
    var texto by rememberSaveable { mutableStateOf("") }
    var departamento by rememberSaveable { mutableStateOf("") }
    var porEliminar by remember { mutableStateOf<Empleado?>(null) }
    val visibles = buscar(empleados, texto, departamento)

    Scaffold(
        topBar = { Barra("Empleados") },
        snackbarHost = { SnackbarHost(avisos) },
        floatingActionButton = {
            ExtendedFloatingActionButton(onClick = onNuevo) { Text("Nuevo empleado") }
        }
    ) { espacio ->
        Column(
            Modifier.fillMaxSize().padding(espacio).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = texto,
                onValueChange = { texto = it },
                label = { Text("Buscar por nombre") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Row(
                Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                departamentos.forEach { opcion ->
                    FilterChip(
                        selected = departamento == opcion,
                        onClick = { departamento = if (departamento == opcion) "" else opcion },
                        label = { Text("$opcion (${empleados.count { it.departamento == opcion }})") }
                    )
                }
            }
            Text("Mostrando ${visibles.size} de ${empleados.size} empleados")
            if (visibles.isEmpty()) Text("No hay empleados para mostrar.")
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 88.dp)
            ) {
                items(visibles, key = { it.id }) { empleado ->
                    TarjetaEmpleado(
                        empleado = empleado,
                        onVer = { onVer(empleado.id) },
                        onEditar = { onEditar(empleado.id) },
                        onEliminar = { porEliminar = empleado }
                    )
                }
            }
        }
    }

    porEliminar?.let { empleado ->
        DialogoEliminar(
            nombre = empleado.nombreCompleto,
            onConfirmar = {
                porEliminar = null
                onEliminar(empleado.id)
            },
            onCancelar = { porEliminar = null }
        )
    }
}

@Composable
fun TarjetaEmpleado(
    empleado: Empleado,
    onVer: () -> Unit,
    onEditar: () -> Unit,
    onEliminar: () -> Unit
) {
    Card(onClick = onVer, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp)) {
            Text(empleado.nombreCompleto, style = MaterialTheme.typography.titleMedium)
            Text("${empleado.cargo} · ${empleado.departamento}")
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onEditar) { Text("Editar") }
                TextButton(onClick = onEliminar) {
                    Text("Eliminar", color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}
