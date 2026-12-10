package com.duoc.pizzeriaapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.duoc.pizzeriaapp.data.model.Pedido
import com.duoc.pizzeriaapp.utils.formatearPrecio

/**
 * Pantalla de detalle de un pedido: muestra el cliente, el estado, cada producto con su precio y
 * el desglose del total (subtotal, descuento aplicado y total final).
 *
 * Es una pantalla "hija" de Pedidos: no forma parte del menú, se llega a ella tocando un pedido
 * de la lista y se vuelve con el botón "Volver" o con el botón Atrás del teléfono.
 *
 * Muestra el pedido tal como estaba al abrir el detalle. Si el estado cambia después (por
 * ejemplo, de preparación a listo), hay que volver a abrirlo para verlo actualizado.
 *
 * @param pedido pedido cuyo detalle se muestra.
 * @param onVolver función que se ejecuta al tocar "Volver", para regresar a la lista de pedidos.
 * @param modifier ajustes de diseño que le pasa quien la usa.
 */
@Composable
fun PedidoDetalleScreen(
    pedido: Pedido,
    onVolver: () -> Unit,
    modifier: Modifier = Modifier,
    onCompartir: (() -> Unit)? = null) {
    Column(modifier = modifier.padding(16.dp)) {
        TextButton(onClick = onVolver) { Text("← Volver") }

        Text("Pedido de ${pedido.cliente.nombre}")
        Text("Estado: ${pedido.estado.texto}")
        Spacer(modifier = Modifier.height(12.dp))

        pedido.productos.forEach { producto ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(producto.nombre)
                Text(formatearPrecio(producto.precio))
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text("Subtotal: ${formatearPrecio(pedido.calcularSubtotal())}")
        Text("Descuento: -${formatearPrecio(pedido.calcularMontoDescuento())}")
        Text("Total: ${formatearPrecio(pedido.totalPedido)}")

        if (onCompartir != null) {
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onCompartir, modifier = Modifier.fillMaxWidth()) {
                Text("Compartir pedido")
            }
        }
    }
}