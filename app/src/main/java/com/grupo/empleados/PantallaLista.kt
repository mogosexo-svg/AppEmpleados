package com.grupo.empleados

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ElevatedCard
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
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
            ExtendedFloatingActionButton(
                onClick = onNuevo,
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onSecondary
            ) { Text("Nuevo empleado") }
        }
    ) { espacio ->
        Column(
            Modifier.fillMaxSize().padding(espacio).padding(horizontal = 16.dp).padding(top = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Resumen(empleados)
            OutlinedTextField(
                value = texto,
                onValueChange = { texto = it },
                label = { Text("Buscar por nombre") },
                singleLine = true,
                shape = RoundedCornerShape(28.dp),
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
            Text(
                "Mostrando ${visibles.size} de ${empleados.size} empleados",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (visibles.isEmpty()) {
                Text(
                    "No hay empleados para mostrar.",
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().padding(32.dp)
                )
            }
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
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
    ElevatedCard(onClick = onVer, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp)) {
        Column(Modifier.padding(start = 16.dp, top = 16.dp, end = 8.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Avatar(empleado)
                Column(Modifier.weight(1f)) {
                    Text(
                        empleado.nombreCompleto,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(empleado.cargo, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Etiqueta(empleado.departamento)
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onEditar) { Text("Editar") }
                TextButton(onClick = onEliminar) {
                    Text("Eliminar", color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

@Composable
fun Resumen(empleados: List<Empleado>) {
    Row(
        Modifier.fillMaxWidth()
            .background(Color(0xFF2B4170), RoundedCornerShape(20.dp))
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Indicador("Equipo", "${empleados.size}")
        Indicador("Áreas activas", "${empleados.distinctBy { it.departamento }.size}")
        Indicador("Salario promedio", "$${promedioSalario(empleados)}")
    }
}

@Composable
fun Indicador(titulo: String, valor: String) {
    Column {
        Text(valor, color = Color.White, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
        Text(titulo, color = Color.White, style = MaterialTheme.typography.labelMedium)
    }
}
