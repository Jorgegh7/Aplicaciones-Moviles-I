package com.duoc.pizzeriaapp.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.duoc.pizzeriaapp.ui.R
import kotlinx.coroutines.delay

/**
 * Pantalla de arranque (splash) de la app, es lo primero que ve el usuario al abrirla.
 *
 * Muestra el logo de Pizzería Di Lorenzo con un indicador de progreso y el mensaje "Cargando
 * datos...", sobre un fondo crema. La secuencia dura unos 5 segundos:
 * 1. El contenido aparece gradualmente (Fade In, 1 segundo).
 * 2. Se queda visible 3 segundos.
 * 3. Se difumina (Fade Out, 1 segundo).
 * 4. Avisa que terminó, para que la app pase a la pantalla de inicio.
 *
 * @param onTerminar función que se ejecuta cuando termina la secuencia, para pasar a la
 * pantalla principal.
 * @param modifier ajustes de diseño que le pasa quien la usa.
 */
@Composable
fun SplashScreen(onTerminar: () -> Unit, modifier: Modifier = Modifier) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        visible = true      // empieza el Fade In
        delay(3000)         // el logo se queda en pantalla
        visible = false     // empieza el Fade Out
        delay(1000)         // se espera a que termine la animación
        onTerminar()        // avisa para pasar al Inicio
    }

    Box(
        modifier = modifier.fillMaxSize().background(Color(0xFFFAF1DC)),
        contentAlignment = Alignment.Center
    ) {
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(animationSpec = tween(1000)),
            exit = fadeOut(animationSpec = tween(1000))
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Image(
                    painter = painterResource(R.drawable.logo_pizzeria),
                    contentDescription = "Logo Pizzería Di Lorenzo",
                    modifier = Modifier.size(260.dp)
                )
                Spacer(modifier = Modifier.height(24.dp))
                CircularProgressIndicator()
                Spacer(modifier = Modifier.height(12.dp))
                Text("Cargando datos...")
            }
        }
    }
}