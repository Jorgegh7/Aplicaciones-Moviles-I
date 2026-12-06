package com.duoc.pizzeriaapp.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.duoc.pizzeriaapp.ui.Pantallas

/**
 * Barra superior de la app, con dos accesos de menú:
 * - A la izquierda, un botón de hamburguesa que abre el menú lateral MenuLateral.
 * - A la derecha, un botón de tres puntos que despliega un DropdownMenu con las pantallas
 *   Clientes, Productos y Pedidos, cada una con su ícono.
 *
 * @param onAbrirMenu función que se ejecuta al tocar la hamburguesa, para abrir el menú lateral.
 * @param onSeleccionar función que se ejecuta con la pantalla elegida en el menú desplegable.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraSuperior(
    onAbrirMenu: () -> Unit,
    onSeleccionar: (Pantallas) -> Unit
) {
    var expandido by remember { mutableStateOf(false) }

    TopAppBar(
        title = { Text("Pizzería Di Lorenzo") },
        navigationIcon = {
            IconButton(onClick = onAbrirMenu) {
                Icon(Icons.Default.Menu, contentDescription = "Abrir menú lateral")
            }
        },
        actions = {
            Box {
                IconButton(onClick = { expandido = true }) {
                    Icon(Icons.Default.MoreVert, contentDescription = "Menú")
                }
                DropdownMenu(
                    expanded = expandido,
                    onDismissRequest = { expandido = false },
                    modifier = Modifier.width(200.dp)
                ) {
                    Pantallas.entries.filter { it != Pantallas.INICIO }.forEach { pantalla ->
                        DropdownMenuItem(
                            text = { Text(pantalla.titulo) },
                            leadingIcon = { Icon(pantalla.icono, contentDescription = pantalla.titulo) },
                            onClick = {
                                expandido = false
                                onSeleccionar(pantalla)
                            }
                        )
                    }
                }
            }
        }
    )
}