package com.duoc.pizzeriaapp.ui.viewmodel

/**
 * Aviso pendiente para el cliente de un pedido, por ejemplo "Tu pedido va en camino".
 *
 * @param cliente nombre del cliente al que se avisa.
 * @param mensaje texto del aviso.
 */
data class AvisoPedido(val cliente: String, val mensaje: String)