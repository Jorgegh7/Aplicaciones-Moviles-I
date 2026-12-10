package com.duoc.pizzeriaapp.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

/**
 * Selector desplegable genérico: un botón que muestra la opción elegida (o un título si todavía
 * no hay ninguna) y, al tocarlo, abre una lista para elegir una opción.
 *
 * Funciona con cualquier tipo de dato. Por eso es genérico ([T]): se usa para elegir un cliente
 * y para elegir un producto en la pantalla de pedidos, y le basta con que quien lo usa indique
 * cómo mostrar cada opción como texto.
 *
 * No guarda la opción elegida: la recibe de afuera y avisa cuando el usuario elige otra.
 *
 * @param T tipo de las opciones (por ejemplo, `Cliente` o `ProductoItem`).
 * @param titulo texto que muestra el botón mientras no hay una opción elegida.
 * @param opciones lista de opciones que se ofrecen en el desplegable.
 * @param seleccionado opción elegida ahora, o `null` si todavía no se eligió ninguna.
 * @param texto función que convierte una opción en el texto que se muestra (por ejemplo,
 * `{ it.nombre }`).
 * @param onSeleccionar función que se ejecuta con la opción que el usuario tocó.
 */

@Composable
fun <T> Selector(
    titulo: String,
    opciones: List<T>,
    seleccionado: T?,
    texto: (T) -> String,
    onSeleccionar: (T) -> Unit
) {
    var expandido by remember { mutableStateOf(false) }

    Box {
        OutlinedButton(onClick = { expandido = true }, modifier = Modifier.fillMaxWidth()) {
            Text(if (seleccionado != null) texto(seleccionado) else titulo)
        }
        DropdownMenu(expanded = expandido, onDismissRequest = { expandido = false }) {
            opciones.forEach { opcion ->
                DropdownMenuItem(
                    text = { Text(texto(opcion)) },
                    onClick = {
                        expandido = false
                        onSeleccionar(opcion)
                    }
                )
            }
        }
    }
}