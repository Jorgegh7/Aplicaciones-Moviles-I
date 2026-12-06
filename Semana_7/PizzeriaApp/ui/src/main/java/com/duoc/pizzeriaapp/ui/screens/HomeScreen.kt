package com.duoc.pizzeriaapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.duoc.pizzeriaapp.ui.viewmodel.MainViewModel
import com.duoc.pizzeriaapp.utils.formatearPrecio

/**
 * Pantalla de inicio de la app, en formato dashboard: un saludo y tarjetas con el resumen del
 * negocio (cantidad de clientes, cantidad de pedidos, último cliente registrado y total vendido).
 *
 * Los datos los entrega el ResumenViewModel como LiveData, así que las tarjetas se
 * actualizan solas cuando se registra un cliente o un pedido.
 *
 * @param viewModel entrega los totales del resumen.
 * @param onIrAClientes función que se ejecuta al tocar el botón, para navegar a Clientes.
 * @param modifier ajustes de diseño que le pasa quien la usa (por ejemplo, el margen del Scaffold).
 */
@Composable
fun HomeScreen(viewModel: MainViewModel,
               onIrAClientes: () -> Unit,
               modifier: Modifier = Modifier) {

    val clientes = viewModel.totalClientes.observeAsState(0)
    val pedidos = viewModel.totalPedidos.observeAsState(0)
    val ultimo = viewModel.ultimoCliente.observeAsState("")
    val vendido = viewModel.totalVendido.observeAsState(0.0)

    Column(modifier = modifier
        .verticalScroll(rememberScrollState())
        .padding(16.dp)) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "Bienvenidos a la mejor pizzería de la ciudad",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            TarjetaDato("Clientes", "${clientes.value}", Modifier.weight(1f))
            TarjetaDato("Pedidos", "${pedidos.value}", Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(12.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Último cliente: ${ultimo.value}")
                Text("Total vendido: ${formatearPrecio(vendido.value)}")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = onIrAClientes) {
            Text("Registrar cliente")
        }
    }
}

@Composable
fun TarjetaDato(titulo: String, valor: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(titulo)
            Text(valor, style = MaterialTheme.typography.headlineMedium)
        }
    }
}