package com.duoc.pizzeriaapp.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.duoc.pizzeriaapp.ui.Pantallas

/**
 * Marco común de las pantallas principales: barra superior con el título, barra de
 * navegación inferior y el contenido de la pantalla en medio.
 *
 * @param titulo título de la barra superior.
 * @param pantallaActual pantalla que se muestra, resaltada en la barra inferior.
 * @param onNavegar función que se ejecuta con la pantalla elegida en la barra inferior.
 * @param snackbarHost lugar donde se muestran los avisos emergentes.
 * @param contenido contenido de la pantalla; recibe el margen que dejan las barras.
 */
@Composable
fun MarcoApp(
    titulo: String,
    pantallaActual: Pantallas,
    onNavegar: (Pantallas) -> Unit,
    snackbarHost: @Composable () -> Unit = {},
    contenido: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { BarraTitulo(titulo) },
        bottomBar = { BarraInferior(pantallaActual, onNavegar) },
        snackbarHost = snackbarHost,
        content = contenido
    )
}