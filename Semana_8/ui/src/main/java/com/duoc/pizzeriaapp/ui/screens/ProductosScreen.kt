package com.duoc.pizzeriaapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.duoc.pizzeriaapp.data.model.ProductoItem

import com.duoc.pizzeriaapp.ui.viewmodel.ConsultaViewModel
import com.duoc.pizzeriaapp.utils.formatearPrecio
import kotlin.collections.emptyList

/**
 * Pantalla de productos: muestra el menú de pizzas de la pizzería, cada una en una tarjeta con
 * su nombre y su precio. Al tocar una tarjeta se abre el detalle del producto, con sus
 * ingredientes y el inventario.
 *
 * Es una pantalla de solo lectura: no permite agregar ni modificar productos. La lista viene
 * del ResumenViewModel, que la lee del repositorio.
 *
 * @param viewModel entrega la lista de productos.
 * @param onSeleccionar función que se ejecuta con el producto tocado, para abrir su detalle.
 * @param modifier ajustes de diseño que le pasa quien la usa (por ejemplo, el margen del Scaffold).
 */
@Composable
fun ProductosScreen(viewModel: ConsultaViewModel,
                    onSeleccionar: (ProductoItem) -> Unit,
                    modifier: Modifier = Modifier) {

    val productos = viewModel.listaProductos.observeAsState(emptyList())

    Column(modifier = modifier.padding(16.dp)) {
        Text("Nuestras pizzas")

        LazyColumn {
            items(productos.value) { producto ->
                Card(
                    onClick = { onSeleccionar(producto) },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(producto.nombre)
                            Text(formatearPrecio(producto.precio.toDouble()))
                        }
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "Ver detalle")
                    }
                }
            }
        }
    }
}