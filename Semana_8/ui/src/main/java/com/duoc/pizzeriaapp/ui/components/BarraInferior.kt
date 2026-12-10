package com.duoc.pizzeriaapp.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.duoc.pizzeriaapp.ui.Pantallas

/**
 * Barra de navegación inferior con un acceso por cada pantalla principal.
 *
 * @param pantallaActual pantalla que se está mostrando, que aparece resaltada.
 * @param onSeleccionar función que se ejecuta con la pantalla elegida.
 */
@Composable
fun BarraInferior(pantallaActual: Pantallas, onSeleccionar: (Pantallas) -> Unit) {
    NavigationBar {
        Pantallas.entries.forEach { pantalla ->
            NavigationBarItem(
                selected = pantalla == pantallaActual,
                onClick = { onSeleccionar(pantalla) },
                icon = { Icon(pantalla.icono, contentDescription = pantalla.titulo) },
                label = { Text(pantalla.titulo) }
            )
        }
    }
}