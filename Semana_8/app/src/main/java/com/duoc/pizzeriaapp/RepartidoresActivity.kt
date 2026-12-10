package com.duoc.pizzeriaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.duoc.pizzeriaapp.ui.Pantallas
import com.duoc.pizzeriaapp.ui.components.MarcoApp
import com.duoc.pizzeriaapp.ui.screens.RepartidoresScreen
import com.duoc.pizzeriaapp.ui.theme.PizzeriaAppTheme
import com.duoc.pizzeriaapp.ui.viewmodel.ConsultaViewModel

/**
 * Activity de repartidores. Solo es el marco de la pantalla: pide el ViewModel a la factory
 * y muestra [RepartidoresScreen] dentro del marco común con la barra de navegación.
 */
class RepartidoresActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PizzeriaAppTheme {
                val consultaViewModel: ConsultaViewModel =
                    viewModel(factory = AppRepositorios.viewModelFactory)

                MarcoApp(
                    titulo = "Repartidores",
                    pantallaActual = Pantallas.REPARTIDORES,
                    onNavegar = { navegarA(it, Pantallas.REPARTIDORES) }
                ) { padding ->
                    RepartidoresScreen(
                        viewModel = consultaViewModel,
                        modifier = Modifier.padding(padding)
                    )
                }
            }
        }
    }
}