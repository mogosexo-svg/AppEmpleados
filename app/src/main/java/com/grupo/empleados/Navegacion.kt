package com.grupo.empleados

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import kotlinx.coroutines.launch

object Rutas {
    const val LISTA = "lista"
    const val DETALLE = "detalle/{id}"
    const val FORMULARIO = "formulario?id={id}"
    fun detalle(id: Int) = "detalle/$id"
    fun formulario(id: Int = 0) = "formulario?id=$id"
}

@Composable
fun Navegacion(modelo: EmpleadosViewModel) {
    val nav = rememberNavController()
    val avisos = remember { SnackbarHostState() }
    val alcance = rememberCoroutineScope()
    val idArgumento = listOf(navArgument("id") { type = NavType.IntType })
    val idOpcional = listOf(navArgument("id") { type = NavType.IntType; defaultValue = 0 })

    fun volverALista(mensaje: String) {
        nav.popBackStack(Rutas.LISTA, inclusive = false)
        alcance.launch { avisos.showSnackbar(mensaje) }
    }

    fun eliminar(id: Int) {
        modelo.eliminar(id)
        volverALista("Empleado eliminado")
    }

    NavHost(
        navController = nav,
        startDestination = Rutas.LISTA,
        enterTransition = { slideInHorizontally { it } + fadeIn() },
        exitTransition = { fadeOut() },
        popEnterTransition = { fadeIn() },
        popExitTransition = { slideOutHorizontally { it } + fadeOut() }
    ) {
        composable(Rutas.LISTA) {
            PantallaLista(
                empleados = modelo.empleados,
                avisos = avisos,
                onNuevo = { nav.navigate(Rutas.formulario()) },
                onVer = { nav.navigate(Rutas.detalle(it)) },
                onEditar = { nav.navigate(Rutas.formulario(it)) },
                onEliminar = { eliminar(it) }
            )
        }
        composable(Rutas.DETALLE, arguments = idArgumento) {
            val id = it.arguments?.getInt("id") ?: 0
            PantallaDetalle(
                empleado = modelo.porId(id),
                onEditar = { nav.navigate(Rutas.formulario(id)) },
                onEliminar = { eliminar(id) },
                onVolver = { nav.popBackStack(Rutas.LISTA, inclusive = false) }
            )
        }
        composable(Rutas.FORMULARIO, arguments = idOpcional) {
            val id = it.arguments?.getInt("id") ?: 0
            PantallaFormulario(
                inicial = modelo.porId(id) ?: Empleado(),
                empleados = modelo.empleados,
                onGuardar = { empleado ->
                    modelo.guardar(empleado)
                    volverALista("Empleado guardado")
                },
                onVolver = { nav.popBackStack() }
            )
        }
    }
}
