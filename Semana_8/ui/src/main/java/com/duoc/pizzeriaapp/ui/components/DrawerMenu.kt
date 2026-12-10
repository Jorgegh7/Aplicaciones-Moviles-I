package com.duoc.pizzeriaapp.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.duoc.pizzeriaapp.ui.Pantallas

/**
 * Menú lateral (drawer) se desliza desde la izquierda con una opción
 * por cada pantalla, cada una con su ícono. La opción de la pantalla actual aparece resaltada.
 *
 * Envuelve al resto de la app, que se recibe como [contenido]. Mientras el panel está abierto,
 * oscurece el contenido y se cierra al tocar fuera de él.
 *
 * @param drawerState estado que indica si el panel está abierto o cerrado. Permite abrirlo
 * y cerrarlo desde afuera.
 * @param pantallaActual pantalla que se muestra ahora, para marcarla como seleccionada.
 * @param onSeleccionar función que se ejecuta con la pantalla que el usuario tocó.
 * @param contenido el resto de la app (barras y pantallas), que queda detrás del panel.
 */
@Composable
fun MenuLateral(
    drawerState: DrawerState,
    pantallaActual: Pantallas,
    onSeleccionar: (Pantallas) -> Unit,
    contenido: @Composable () -> Unit
) {
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    text = "Pizzería Di Lorenzo",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(16.dp)
                )
                HorizontalDivider()
                Pantallas.entries.forEach { pantalla ->
                    NavigationDrawerItem(
                        label = { Text(pantalla.titulo) },
                        icon = { Icon(pantalla.icono, contentDescription = pantalla.titulo) },
                        selected = pantalla == pantallaActual,
                        onClick = { onSeleccionar(pantalla) },
                        modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                    )
                }
            }
        },
        content = contenido
    )
}