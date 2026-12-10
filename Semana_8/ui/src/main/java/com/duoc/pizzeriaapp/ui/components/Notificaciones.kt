package com.duoc.pizzeriaapp.ui.components

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import com.duoc.pizzeriaapp.ui.viewmodel.RegistroViewModel

/**
 * Vigila el mensaje pendiente del ResumenViewModel y lo muestra como notificación dentro de
 * la app (un Snackbar, la barra que aparece abajo unos segundos). No son notificaciones del
 * sistema Android.
 *
 * Se usa para el aviso del descuento al registrar un pedido y para el aviso de "pedido listo".
 *
 * @param viewModel fuente de los mensajes; expone el mensaje pendiente y permite borrarlo.
 * @param snackbarHostState estado del Snackbar, el mismo que usa el Scaffold para dibujarlo.
 */
@Composable
fun EscucharNotificaciones(viewModel: RegistroViewModel, snackbarHostState: SnackbarHostState) {
    val mensaje by viewModel.mensaje.observeAsState()

    // Se ejecuta cada vez que cambia el mensaje
    LaunchedEffect(mensaje) {
        mensaje?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.mensajeMostrado()
        }
    }
}