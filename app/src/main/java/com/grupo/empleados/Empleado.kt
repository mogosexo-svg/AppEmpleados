package com.grupo.empleados

data class Empleado(
    val id: Int = 0,
    val nombres: String = "",
    val apellidos: String = "",
    val cedula: String = "",
    val cargo: String = "",
    val departamento: String = "",
    val correo: String = "",
    val telefono: String = "",
    val salario: String = "",
    val fechaIngreso: String = ""
) {
    val nombreCompleto get() = "$nombres $apellidos"
}

val departamentos = listOf("Ventas", "Sistemas", "Finanzas", "Bodega")

val empleadosEjemplo = listOf(
    Empleado(1, "Ana", "Torres", "1710034065", "Vendedora", "Ventas", "ana@empresa.com", "0991112221", "650", "15/03/2023"),
    Empleado(2, "Luis", "Mora", "1712345675", "Programador", "Sistemas", "luis@empresa.com", "0991112222", "1200", "10/01/2022"),
    Empleado(3, "Carla", "Vega", "0102030400", "Contadora", "Finanzas", "carla@empresa.com", "0991112223", "950.50", "05/06/2021"),
    Empleado(4, "Pedro", "Salas", "0912345675", "Bodeguero", "Bodega", "pedro@empresa.com", "0991112224", "520", "20/09/2024"),
    Empleado(5, "Elena", "Ruiz", "1812345674", "Soporte", "Sistemas", "elena@empresa.com", "0991112225", "800", "01/02/2025")
)
