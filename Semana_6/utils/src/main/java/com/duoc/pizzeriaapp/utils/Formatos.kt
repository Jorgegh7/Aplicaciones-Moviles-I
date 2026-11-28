package com.duoc.pizzeriaapp.utils

import java.util.Locale

// Da formato de pesos chilenos a un monto, con punto de miles y sin decimales.
fun formatearPrecio(monto: Double): String {
    return "$" + String.format(Locale("es", "CL"), "%,.0f", monto)
}


 // Comprueba que un nombre de persona sea válido: entre 2 y 50 caracteres, formado solo por
 // letras (con tildes y ñ), espacios, guiones y apóstrofes.
fun esNombreValido(nombre: String): Boolean {
    return nombre.trim().matches(Regex("^[A-Za-zÁÉÍÓÚáéíóúÑñÜü' -]{2,50}$"))
}