package com.grupo.empleados

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class EmpleadosViewModel : ViewModel() {
    var empleados by mutableStateOf(empleadosEjemplo)
        private set
    private var siguienteId = empleadosEjemplo.size + 1

    fun porId(id: Int) = empleados.find { it.id == id }

    fun guardar(empleado: Empleado) {
        empleados = if (empleado.id == 0) {
            empleados + empleado.copy(id = siguienteId++)
        } else {
            empleados.map { if (it.id == empleado.id) empleado else it }
        }
    }

    fun eliminar(id: Int) {
        empleados = empleados.filter { it.id != id }
    }
}
