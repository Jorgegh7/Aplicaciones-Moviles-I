package com.duoc.pizzeriaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.duoc.pizzeriaapp.ui.Pantallas
import com.duoc.pizzeriaapp.ui.components.EscucharNotificaciones
import com.duoc.pizzeriaapp.ui.components.MarcoApp
import com.duoc.pizzeriaapp.ui.screens.ClientesScreen
import com.duoc.pizzeriaapp.ui.theme.PizzeriaAppTheme
import com.duoc.pizzeriaapp.ui.viewmodel.RegistroViewModel

/**
 * Activity de clientes. Solo es el marco de la pantalla: pide el ViewModel a la factory
 * y muestra [ClientesScreen] dentro del marco común con la barra de navegación.
 */
class ClientesActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PizzeriaAppTheme {
                val registroViewModel: RegistroViewModel =
                    viewModel(factory = AppRepositorios.viewModelFactory)
                val snackbarHostState = remember { SnackbarHostState() }

                EscucharNotificaciones(registroViewModel, snackbarHostState)

                MarcoApp(
                    titulo = "Clientes",
                    pantallaActual = Pantallas.CLIENTES,
                    onNavegar = { navegarA(it, Pantallas.CLIENTES) },
                    snackbarHost = { SnackbarHost(snackbarHostState) }
                ) { padding ->
                    ClientesScreen(
                        viewModel = registroViewModel,
                        modifier = Modifier.padding(padding)
                    )
                }
            }
        }
    }
}