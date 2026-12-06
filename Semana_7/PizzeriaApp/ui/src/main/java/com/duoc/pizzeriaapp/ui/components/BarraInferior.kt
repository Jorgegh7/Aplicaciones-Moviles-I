package com.duoc.pizzeriaapp.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.duoc.pizzeriaapp.ui.Pantallas

/**
 * Barra de navegación inferior con un botón por cada pantalla de [com.duoc.pizzeriaapp.ui.Pantallas].
 *
 * Resalta la pantalla actual y avisa cuál se tocó, sin cambiar de pantalla por sí misma:
 * quien la usa decide qué hacer con la selección.
 *
 * @param pantallaActual pantalla que se muestra ahora, para marcarla como seleccionada.
 * @param onSeleccionar función que se ejecuta con la pantalla que el usuario tocó.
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