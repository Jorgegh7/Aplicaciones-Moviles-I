package com.duoc.pizzeriaapp.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable

/**
 * Envuelve el contenido de una pantalla con una animación Fade. Aparece gradualmente al
 * mostrarse (Fade In) y se difumina al ocultarse (Fade Out).
 *
 * @param visible indica si el contenido debe verse; al cambiar, se dispara la animación.
 * @param contenido pantalla o elemento que se anima.
 */
@Composable
fun Transicion(visible: Boolean, contenido: @Composable () -> Unit) {
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(animationSpec = tween(durationMillis = 400, delayMillis = 400)),
        exit = fadeOut(animationSpec = tween(durationMillis = 400))
    ) {
        contenido()
    }
}