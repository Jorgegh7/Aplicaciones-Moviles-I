package com.duoc.pizzeriaapp.data.model

/**
 * Estados de un repartidor.
 *
 * @param texto nombre legible del estado, para mostrar en pantalla.
 */
enum class EstadoRepartidor(val texto: String) {
    DISPONIBLE("Disponible"),
    REPARTO("En reparto")
}