package com.grupo.empleados

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun cedulaValida(cedula: String): Boolean {
    if (!cedula.matches(Regex("[0-9]{10}"))) return false
    val provincia = cedula.take(2).toInt()
    if (provincia !in 1..24 && provincia != 30) return false
    if (cedula[2].digitToInt() > 5) return false
    val suma = cedula.take(9).mapIndexed { i, c ->
        val valor = c.digitToInt() * if (i % 2 == 0) 2 else 1
        if (valor > 9) valor - 9 else valor
    }.sum()
    return (10 - suma % 10) % 10 == cedula[9].digitToInt()
}

fun fechaValida(texto: String): Boolean {
    if (!texto.matches(Regex("[0-9]{2}/[0-9]{2}/[0-9]{4}"))) return false
    val formato = SimpleDateFormat("dd/MM/yyyy", Locale.US)
    formato.isLenient = false
    return try {
        formato.parse(texto)?.after(Date()) == false
    } catch (e: java.text.ParseException) {
        false
    }
}

fun salarioValido(texto: String) =
    texto.matches(Regex("[0-9]{1,6}([.][0-9]{1,2})?")) && texto.toDouble() > 0

fun correoValido(texto: String) =
    texto.matches(Regex("[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+([.][A-Za-z0-9-]+)*[.][A-Za-z]{2,}"))

fun validar(e: Empleado, otros: List<Empleado>): Map<String, String> {
    val errores = mutableMapOf<String, String>()
    if (e.nombres.isBlank()) errores["nombres"] = "Los nombres son obligatorios"
    if (e.apellidos.isBlank()) errores["apellidos"] = "Los apellidos son obligatorios"
    if (e.cargo.isBlank()) errores["cargo"] = "El cargo es obligatorio"
    if (e.departamento.isBlank()) errores["departamento"] = "Elija un departamento"
    if (e.cedula.length != 10) errores["cedula"] = "La cédula debe tener 10 dígitos"
    else if (!cedulaValida(e.cedula)) errores["cedula"] = "La cédula no es válida en Ecuador"
    else if (otros.any { it.cedula == e.cedula && it.id != e.id }) errores["cedula"] = "La cédula ya está registrada"
    if (!correoValido(e.correo)) errores["correo"] = "Ingrese un correo válido"
    if (!e.telefono.matches(Regex("0[0-9]{8,9}"))) errores["telefono"] = "Debe empezar con 0 y tener 9 o 10 dígitos"
    if (!salarioValido(e.salario)) errores["salario"] = "Ingrese un número mayor a 0, máximo 2 decimales"
    if (!fechaValida(e.fechaIngreso)) errores["fecha"] = "Use dd/mm/aaaa y una fecha que no sea futura"
    return errores
}

fun buscar(lista: List<Empleado>, texto: String, departamento: String) =
    lista.filter {
        it.nombreCompleto.contains(texto.trim(), ignoreCase = true) &&
            (departamento.isEmpty() || it.departamento == departamento)
    }.sortedBy { it.apellidos.lowercase() }

fun promedioSalario(lista: List<Empleado>) =
    if (lista.isEmpty()) 0 else (lista.sumOf { it.salario.toDouble() } / lista.size).toInt()
