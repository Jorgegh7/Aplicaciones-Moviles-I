package com.duoc.pizzeriaapp.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.duoc.pizzeriaapp.ui.viewmodel.MainViewModel
import com.duoc.pizzeriaapp.utils.formatearPrecio

/**
 * Pantalla de inicio de la app: logo, descripción breve, resumen del negocio (clientes,
 * pedidos, último cliente y total vendido) y botones para ir a las demás pantallas.
 *
 * Los datos los entrega [MainViewModel] como LiveData, así que el resumen se actualiza solo.
 * La pantalla no sabe cómo se navega: avisa con funciones y quien la usa decide qué abrir.
 *
 * @param viewModel entrega los totales del resumen.
 * @param onIrAClientes función que se ejecuta al tocar el botón "Clientes".
 * @param onIrAPedidos función que se ejecuta al tocar el botón "Pedidos".
 * @param logoRes recurso de imagen del logo; si es null, no se muestra el logo.
 * @param modifier ajustes de diseño que le pasa quien la usa (por ejemplo, el margen del Scaffold).
 */
@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    onIrAClientes: () -> Unit,
    onIrAPedidos: () -> Unit = {},
    onIrARepartidores: () -> Unit = {},
    onIrAProductos: () -> Unit = {},
    @DrawableRes logoRes: Int? = null,
    modifier: Modifier = Modifier
) {
    val clientes = viewModel.totalClientes.observeAsState(0)
    val pedidos = viewModel.totalPedidos.observeAsState(0)
    val ultimo = viewModel.ultimoCliente.observeAsState("")
    val vendido = viewModel.totalVendido.observeAsState(0.0)

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (logoRes != null) {
            Image(
                painter = painterResource(logoRes),
                contentDescription = "Logo de la pizzería",
                modifier = Modifier.size(120.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        Text(
            text = "Pizzería Di Lorenzo",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "Gestiona clientes, productos y pedidos de la pizzería en un solo lugar.",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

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

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onIrAPedidos, modifier = Modifier.fillMaxWidth()) {
            Text("Pedidos")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = onIrAProductos, modifier = Modifier.fillMaxWidth()) {
            Text("Productos")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = onIrAClientes, modifier = Modifier.fillMaxWidth()) {
            Text("Clientes")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = onIrARepartidores, modifier = Modifier.fillMaxWidth()) {
            Text("Repartidores")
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