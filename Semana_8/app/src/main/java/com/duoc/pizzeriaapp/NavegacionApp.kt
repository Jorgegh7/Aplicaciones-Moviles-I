package com.duoc.pizzeriaapp

import android.app.Activity
import android.content.Intent
import com.duoc.pizzeriaapp.ui.Pantallas

/**
 * Navega a [destino] desde la barra inferior, sin animación de transición para que la barra
 * se vea fija. Si ya estás en [destino] no hace nada. Volver al inicio cierra la Activity actual;
 * ir a otra pantalla cierra la actual salvo que se parta desde el inicio, que queda debajo.
 */
fun Activity.navegarA(destino: Pantallas, actual: Pantallas) {
    if (destino == actual) return

    if (destino == Pantallas.INICIO) {
        finish()
    } else {
        val clase = when (destino) {
            Pantallas.PEDIDOS -> PedidosActivity::class.java
            Pantallas.CLIENTES -> ClientesActivity::class.java
            Pantallas.PRODUCTOS -> ProductosActivity::class.java
            else -> RepartidoresActivity::class.java
        }
        startActivity(Intent(this, clase))
        if (actual != Pantallas.INICIO) finish()
    }
    @Suppress("DEPRECATION")
    overridePendingTransition(0, 0)
}