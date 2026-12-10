package com.duoc.pizzeriaapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.duoc.pizzeriaapp.ui.viewmodel.ConsultaViewModel

/**
 * Pantalla de repartidores: lista cada repartidor con su teléfono y su estado
 * (disponible o en reparto).
 *
 * @param viewModel entrega la lista de repartidores.
 * @param modifier ajustes de diseño que le pasa quien la usa (por ejemplo, el margen del Scaffold).
 */
@Composable
fun RepartidoresScreen(viewModel: ConsultaViewModel, modifier: Modifier = Modifier) {
    val repartidores = viewModel.listaRepartidores.observeAsState(emptyList())

    LazyColumn(modifier = modifier.padding(16.dp)) {
        item {
            Text("Repartidores: ${repartidores.value.size}")
            Spacer(modifier = Modifier.height(8.dp))
        }
        items(repartidores.value) { repartidor ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(repartidor.nombre, style = MaterialTheme.typography.titleMedium)
                    Text("Teléfono: ${repartidor.telefono}")
                    Text("Estado: ${repartidor.estadoRepartidor.texto}")
                }
            }
        }
    }
}