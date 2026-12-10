package com.duoc.pizzeriaapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.duoc.pizzeriaapp.data.model.ProductoItem

import com.duoc.pizzeriaapp.ui.viewmodel.ConsultaViewModel
import com.duoc.pizzeriaapp.utils.formatearPrecio

/**
 * Pantalla de detalle de un producto: muestra su nombre y precio, la lista de ingredientes con
 * las unidades que hay de cada uno en el inventario, y cuántas pizzas se pueden preparar con
 * el stock actual.
 *
 * Es una pantalla "hija" de Productos: no forma parte del menú, se llega a ella tocando un
 * producto de la lista y se vuelve con el botón "Volver" o con el botón Atrás del teléfono.
 *
 * La cantidad de pizzas posibles la limita el ingrediente con menos unidades. Por ejemplo, si
 * la masa tiene 20 unidades y el jamón 8, se pueden preparar 8 pizzas.
 *
 * El inventario es de ejemplo y fijo: no baja al registrar pedidos.
 *
 * @param producto producto cuyo detalle se muestra.
 * @param viewModel entrega el stock de cada ingrediente y las pizzas posibles.
 * @param onVolver función que se ejecuta al tocar "Volver", para regresar a la lista de productos.
 * @param modifier ajustes de diseño que le pasa quien la usa.
 */

@Composable
fun ProductoDetalleScreen(
    producto: ProductoItem,
    viewModel: ConsultaViewModel,
    onVolver: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(16.dp)) {
        TextButton(onClick = onVolver) { Text("← Volver") }

        Text(producto.nombre, style = MaterialTheme.typography.headlineMedium)
        Text(formatearPrecio(producto.precio.toDouble()))
        Spacer(modifier = Modifier.height(12.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("Ingredientes e inventario", style = MaterialTheme.typography.titleMedium)
                producto.ingredientes.forEach { ingrediente ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(ingrediente)
                        Text("${viewModel.stockDe(ingrediente)} u.")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text("Se pueden preparar ${viewModel.pizzasPosibles(producto)} pizzas con el stock actual")
    }
}