package com.grupo.empleados

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class EmpleadosTest {
    private val valido = empleadosEjemplo[0]

    @Test
    fun losEjemplosSonValidos() {
        empleadosEjemplo.forEach { assertEquals(it.nombres, emptyMap<String, String>(), validar(it, empleadosEjemplo)) }
    }

    @Test
    fun formularioVacioMarcaLosNueveCampos() {
        assertEquals(9, validar(Empleado(), emptyList()).size)
    }

    @Test
    fun cedulaIncorrecta() {
        listOf("171003406", "1710034066", "9910034065", "17100340a5", "1770034065").forEach { assertFalse(cedulaValida(it)) }
    }

    @Test
    fun cedulaRepetida() {
        assertTrue("cedula" in validar(valido.copy(id = 0), empleadosEjemplo))
    }

    @Test
    fun salarioCorreoYFecha() {
        listOf("0", "-5", "abc", "NaN", "").forEach { assertFalse(salarioValido(it)) }
        assertTrue(salarioValido("950.50"))
        listOf("ana", "ana@", "ana@empresa", "a@@b.com").forEach { assertFalse(correoValido(it)) }
        listOf("31/02/2024", "2024-01-01", "01/01/2999").forEach { assertFalse(fechaValida(it)) }
    }

    @Test
    fun guardaEditaYElimina() {
        val modelo = EmpleadosViewModel()
        modelo.guardar(valido.copy(id = 0, nombres = "Nuevo"))
        assertEquals("Nuevo", modelo.porId(6)?.nombres)
        modelo.guardar(valido.copy(cargo = "Gerente"))
        assertEquals("Gerente", modelo.porId(1)?.cargo)
        modelo.eliminar(1)
        assertEquals(null, modelo.porId(1))
        assertEquals(5, modelo.empleados.size)
    }

    @Test
    fun buscaPorNombreYDepartamento() {
        assertEquals(listOf(5, 2).sorted(), buscar(empleadosEjemplo, "", "Sistemas").map { it.id }.sorted())
        assertEquals(listOf(1), buscar(empleadosEjemplo, "ana tor", "").map { it.id })
    }

    @Test
    fun promedioDeSalarios() {
        assertEquals(824, promedioSalario(empleadosEjemplo))
        assertEquals(0, promedioSalario(emptyList()))
    }
}
