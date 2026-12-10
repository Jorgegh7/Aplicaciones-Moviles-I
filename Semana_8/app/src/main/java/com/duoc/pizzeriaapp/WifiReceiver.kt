package com.duoc.pizzeriaapp

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.widget.Toast

/**
 * Receiver que reacciona a los cambios de conexión del teléfono.
 *
 * Si la conexión activa es Wi-Fi, muestra una alerta indicando que se sincronizan los pedidos.
 */
class WifiReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val conexiones = context.getSystemService(ConnectivityManager::class.java)
        val capacidades = conexiones.getNetworkCapabilities(conexiones.activeNetwork)
        val hayWifi = capacidades?.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) == true

        if (hayWifi) {
            Toast.makeText(context, "Wi-Fi conectado: sincronizando pedidos", Toast.LENGTH_LONG).show()
        }
    }
}