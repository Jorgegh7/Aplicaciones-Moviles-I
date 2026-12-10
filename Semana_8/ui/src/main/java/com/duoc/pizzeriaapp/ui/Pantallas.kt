package com.duoc.pizzeriaapp.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Pantallas principales de la app, con el título y el ícono que usa la barra de navegación.
 */
enum class Pantallas(val titulo: String, val icono: ImageVector) {
    INICIO("Inicio", Icons.Default.Home),
    PEDIDOS("Pedidos", Icons.AutoMirrored.Filled.List),
    CLIENTES("Clientes", Icons.Default.Person),
    PRODUCTOS("Productos", Icons.Default.ShoppingCart),
    REPARTIDORES("Repartidores", Icons.Default.Place)
}