package com.duoc.pizzeriaapp

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat

/**
 * Servicio que avisa al cliente, con una notificación del sistema, cuando su pedido va en
 * camino o llegó.
 *
 * Se ejecuta como servicio en primer plano, así Android no lo detiene si la app pasa a
 * segundo plano. Recibe el nombre del cliente y el mensaje en el intent con que se lo arranca,
 * publica la notificación y se detiene solo.
 */
class PedidoService : Service() {

    companion object {
        const val EXTRA_CLIENTE = "cliente"
        const val EXTRA_MENSAJE = "mensaje"
        private const val CANAL_ID = "pedidos"
    }

    // No es un servicio al que otras partes se conecten, solo se lo arranca
    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val cliente = intent?.getStringExtra(EXTRA_CLIENTE) ?: "cliente"
        val mensaje = intent?.getStringExtra(EXTRA_MENSAJE) ?: "Tu pedido cambió de estado"

        crearCanal()

        val notificacion = NotificationCompat.Builder(this, CANAL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Pedido de $cliente")
            .setContentText(mensaje)
            .setAutoCancel(true)
            .build()

        // Mientras corre, el servicio muestra esta notificación en primer plano
        val tipo = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC
        } else {
            0
        }
        ServiceCompat.startForeground(this, startId, notificacion, tipo)

        // La notificación se queda en pantalla aunque el servicio termine
        ServiceCompat.stopForeground(this, ServiceCompat.STOP_FOREGROUND_DETACH)
        stopSelf(startId)
        return START_NOT_STICKY
    }

    /** Desde Android 8 toda notificación necesita un canal; si ya existe, no hace nada. */
    private fun crearCanal() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val canal = NotificationChannel(
                CANAL_ID,
                "Estado de pedidos",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            getSystemService(NotificationManager::class.java).createNotificationChannel(canal)
        }
    }
}