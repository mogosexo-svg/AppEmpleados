package com.grupo.empleados

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.grupo.empleados.ui.theme.EmpleadosTheme

class MainActivity : ComponentActivity() {
    private val modelo: EmpleadosViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { EmpleadosTheme { Navegacion(modelo) } }
    }
}
