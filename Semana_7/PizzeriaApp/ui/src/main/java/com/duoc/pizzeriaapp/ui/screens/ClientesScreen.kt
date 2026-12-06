package com.duoc.pizzeriaapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.duoc.pizzeriaapp.ui.viewmodel.RegistroViewModel

/**
 * Permite registrar un cliente nuevo y muestra la lista de los ya
 * registrados, cada uno en una tarjeta numerada con su nombre y correo.
 *
 * Los correos se generan automaticamente utilizando el nombre del cliente.
 *
 * La pantalla no guarda clientes por sí misma: los pide al ResumenViewModel y se redibuja
 * sola cuando la lista cambia.
 */
@Composable
fun ClientesScreen(viewModel: RegistroViewModel, modifier: Modifier = Modifier) {
    val clientes = viewModel.listaClientes.observeAsState(emptyList())
    var nombre by remember { mutableStateOf("") }

    LazyColumn(modifier = modifier.padding(16.dp)) {
        item {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del cliente") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            if (nombre.isNotBlank() && !viewModel.nombreValido(nombre)) {
                Text("Usa solo letras, entre 2 y 50 caracteres")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = {
                    viewModel.registrarCliente(nombre.trim())
                    nombre = ""
                },
                enabled = viewModel.nombreValido(nombre)

            ) {
                Text("Registrar cliente")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("Clientes registrados: ${clientes.value.size}")
        }

        itemsIndexed(clientes.value) { indice, cliente ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Cliente Nº ${indice + 1}")
                    Text("Nombre: ${cliente.nombre}")
                    Text("Correo: ${cliente.correo}")
                }
            }
        }
    }
}