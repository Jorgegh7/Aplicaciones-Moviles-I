package com.duoc.pizzeriaapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Pantalla (Compose): solo dibuja lo que entrega el ViewModel. Se suscribe a los LiveData
// con observeAsState y se redibuja sola cuando cambian. Los botones avisan al ViewModel.
@Composable
fun PantallaResumen(viewModel: ResumenViewModel, modifier: Modifier = Modifier) {
    val clientes = viewModel.totalClientes.observeAsState(0)
    val pedidos = viewModel.totalPedidos.observeAsState(0)
    val ultimo = viewModel.ultimoCliente.observeAsState("")

    Column(modifier = modifier.padding(16.dp)) {
        Text(
            text = "Bienvenidos a la mejor pizzería de la ciudad\n\n" +
                    "Clientes registrados: ${clientes.value}\n" +
                    "Pedidos realizados: ${pedidos.value}\n" +
                    "Último cliente: ${ultimo.value}"
        )

        Button(onClick = { viewModel.registrarCliente("Cliente${clientes.value + 1}") }) {
            Text("Registrar cliente")
        }

        Button(onClick = { viewModel.registrarPedido() }) {
            Text("Registrar pedido")
        }
    }
}