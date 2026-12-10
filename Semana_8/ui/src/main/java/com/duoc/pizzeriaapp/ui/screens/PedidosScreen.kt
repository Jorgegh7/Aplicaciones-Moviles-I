package com.duoc.pizzeriaapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.duoc.pizzeriaapp.data.model.Cliente
import com.duoc.pizzeriaapp.data.model.Pedido
import com.duoc.pizzeriaapp.data.model.ProductoItem
import com.duoc.pizzeriaapp.ui.components.Selector
import com.duoc.pizzeriaapp.ui.viewmodel.ConsultaViewModel
import com.duoc.pizzeriaapp.ui.viewmodel.RegistroViewModel
import com.duoc.pizzeriaapp.utils.formatearPrecio
import kotlin.collections.emptyList
import kotlin.collections.isNotEmpty
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.text.input.KeyboardType

/**
 * Pantalla de pedidos: permite armar y registrar un pedido, y muestra la lista de los ya
 * realizados.
 *
 * Armar un pedido tiene tres pasos:
 * 1. Elegir el cliente.
 * 2. Elegir un producto y tocar "Agregar". Se puede repetir para sumar más productos, que se
 *    van mostrando en una tarjeta con su subtotal.
 * 3. Tocar "Registrar pedido", que crea el pedido con todos los productos agregados.
 *
 * Mientras se prepara el pedido, se muestra una barra de progreso con el mensaje "Preparando
 * pedido...". Cada pedido de la lista se puede tocar para abrir su detalle.
 *
 * Los productos agregados son un borrador que vive solo en esta pantalla: se guardan recién al
 * registrar el pedido.
 *
 * @param viewModel entrega clientes, productos y pedidos, el estado del progreso, y registra
 * los pedidos nuevos.
 * @param onSeleccionar función que se ejecuta con el pedido tocado, para abrir su detalle.
 * @param modifier ajustes de diseño que le pasa quien la usa (por ejemplo, el margen del Scaffold).
 */

@Composable
fun PedidosScreen(
    viewModel: RegistroViewModel,
    consultaViewModel: ConsultaViewModel,
    onSeleccionar: (Pedido) -> Unit,
    modifier: Modifier = Modifier,
    onExportar: (() -> Unit)? = null
) {
    val clientes = viewModel.listaClientes.observeAsState(emptyList())
    val productos = consultaViewModel.listaProductos.observeAsState(emptyList())
    val pedidos = viewModel.listaPedidos.observeAsState(emptyList())
    val preparando = viewModel.preparando.observeAsState(false)
    val progreso = viewModel.progreso.observeAsState(0f)

    var clienteElegido by remember { mutableStateOf<Cliente?>(null) }
    var productoElegido by remember { mutableStateOf<ProductoItem?>(null) }
    val productosAgregados = viewModel.productosAgregados.observeAsState(emptyList())
    var cantidad by remember { mutableStateOf("1") }
    val maximo = productoElegido?.let { producto ->
        consultaViewModel.pizzasPosibles(producto) - productosAgregados.value.count { it == producto }
    } ?: 0
    val cantidadInvalida = productoElegido != null && !viewModel.cantidadValida(cantidad, maximo)
    val subtotal = viewModel.subtotal.observeAsState(0)
    val lineas = viewModel.lineasPedido.observeAsState(emptyList())

    LazyColumn(modifier = modifier.padding(16.dp)) {
        item {
            Selector("Elegir cliente", clientes.value, clienteElegido, { it.nombre }) {
                clienteElegido = it
            }
            Spacer(modifier = Modifier.height(8.dp))
            Selector(
                "Elegir producto",
                productos.value,
                productoElegido,
                { "${it.nombre} - ${formatearPrecio(it.precio.toDouble())}" }
            ) {
                productoElegido = it
            }
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = cantidad,
                onValueChange = { cantidad = it },
                enabled = productoElegido != null,
                label = { Text("Cantidad") },
                isError = cantidadInvalida,
                supportingText = {
                    if (cantidadInvalida) {
                        Text(if (maximo > 0) "Ingresa un número entre 1 y $maximo" else "Sin stock disponible")
                    } else if (productoElegido != null) {
                        Text("Disponibles: $maximo")
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(
                    onClick = {
                        productoElegido?.let { viewModel.agregarProducto(it, cantidad.toIntOrNull() ?: 1) }
                        productoElegido = null
                        cantidad = "1"
                    },
                    enabled = productoElegido != null && viewModel.cantidadValida(cantidad, maximo)
                ) {
                    Text("Agregar")
                }
                Button(
                    onClick = {
                        clienteElegido?.let { viewModel.registrarPedido(it, productosAgregados.value) }
                        clienteElegido = null
                    },
                    enabled = clienteElegido != null && productosAgregados.value.isNotEmpty()
                ) {
                    Text("Registrar pedido")
                }
            }

            if (productosAgregados.value.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Productos del pedido (${productosAgregados.value.size})")
                        lineas.value.forEach { (producto, unidades) ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("${producto.nombre} x$unidades")
                                Text(formatearPrecio((producto.precio * unidades).toDouble()))
                            }
                        }
                        Text("Subtotal: ${formatearPrecio(subtotal.value.toDouble())}")
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // La barra solo aparece mientras el ViewModel indica que hay un pedido en preparación
            if (preparando.value) {
                Text("Preparando pedido...")
                LinearProgressIndicator(
                    progress = { progreso.value },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            Text("Pedidos realizados: ${pedidos.value.size}")
            if (onExportar != null) {
                OutlinedButton(onClick = onExportar) { Text("Exportar pedidos") }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        itemsIndexed(pedidos.value) { indice, pedido ->
            Card(
                onClick = { onSeleccionar(pedido) },
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Pedido Nº ${indice + 1}")
                        Text("Cliente: ${pedido.cliente.nombre}")
                        Text("${pedido.productos.size} producto(s) - ${formatearPrecio(pedido.totalPedido)}")
                        Text("Estado: ${pedido.estado.texto}")

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            // Solo aparece si el pedido todavía puede avanzar
                            if (pedido.estado.siguiente() != null) {
                                OutlinedButton(onClick = { viewModel.avanzarEstado(pedido) }) {
                                    Text("Actualizar")
                                }
                            }
                            // Solo aparece si el pedido todavía se puede cancelar
                            if (pedido.estado.puedeCancelarse()) {
                                OutlinedButton(onClick = { viewModel.cancelarPedido(pedido) }) {
                                    Text("Cancelar")
                                }
                            }
                        }
                    }
                    // La flecha indica que la tarjeta se puede tocar
                    Icon(
                        Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = "Ver detalle"
                    )
                }
            }
        }
    }
}