package com.duoc.pizzeriaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.duoc.pizzeriaapp.data.model.ProductoItem
import com.duoc.pizzeriaapp.ui.Pantallas
import com.duoc.pizzeriaapp.ui.components.MarcoApp
import com.duoc.pizzeriaapp.ui.screens.ProductoDetalleScreen
import com.duoc.pizzeriaapp.ui.screens.ProductosScreen
import com.duoc.pizzeriaapp.ui.theme.PizzeriaAppTheme
import com.duoc.pizzeriaapp.ui.viewmodel.ConsultaViewModel

/**
 * Activity de productos. Muestra la lista de [ProductosScreen] y, al tocar un producto,
 * su detalle en [ProductoDetalleScreen], dentro del marco común con la barra de navegación.
 * El botón atrás del sistema cierra primero el detalle.
 */
class ProductosActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PizzeriaAppTheme {
                val consultaViewModel: ConsultaViewModel =
                    viewModel(factory = AppRepositorios.viewModelFactory)
                var productoSeleccionado by remember { mutableStateOf<ProductoItem?>(null) }
                val producto = productoSeleccionado

                BackHandler(enabled = producto != null) { productoSeleccionado = null }

                MarcoApp(
                    titulo = if (producto == null) "Productos" else "Detalle del producto",
                    pantallaActual = Pantallas.PRODUCTOS,
                    onNavegar = { navegarA(it, Pantallas.PRODUCTOS) }
                ) { padding ->
                    if (producto == null) {
                        ProductosScreen(
                            viewModel = consultaViewModel,
                            onSeleccionar = { productoSeleccionado = it },
                            modifier = Modifier.padding(padding)
                        )
                    } else {
                        ProductoDetalleScreen(
                            producto = producto,
                            viewModel = consultaViewModel,
                            onVolver = { productoSeleccionado = null },
                            modifier = Modifier.padding(padding)
                        )
                    }
                }
            }
        }
    }
}