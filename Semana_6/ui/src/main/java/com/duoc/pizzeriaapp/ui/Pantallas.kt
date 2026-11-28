package com.duoc.pizzeriaapp.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

enum class Pantallas(val titulo: String, val icono: ImageVector) {
    INICIO("Inicio", Icons.Default.Home),
    CLIENTES("Clientes", Icons.Default.Person),
    PRODUCTOS("Productos", Icons.Default.ShoppingCart),
    PEDIDOS("Pedidos", Icons.AutoMirrored.Filled.List)
}