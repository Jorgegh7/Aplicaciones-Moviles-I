package com.duoc.pizzeriaapp.data.repository

import com.duoc.pizzeriaapp.data.model.Pedido
import com.duoc.pizzeriaapp.data.model.Repartidor

/** Contrato para consultar repartidores y asignarlos a los pedidos. */
interface RepartidorRepository {

    /** Entrega todos los repartidores con su estado actual. */
    fun listar(): List<Repartidor>

    /**
     * Asigna un repartidor disponible a un pedido que esté listo y lo despacha.
     * Devuelve false si el pedido no está listo o no hay repartidores disponibles.
     */
    fun asignar(pedido: Pedido): Boolean

    /** Marca el pedido como entregado y deja libre a su repartidor. */
    fun finalizarEntrega(pedido: Pedido)
}