package com.duoc.pizzeriaapp.data.repository

import com.duoc.pizzeriaapp.data.model.EstadoPedido
import com.duoc.pizzeriaapp.data.model.Pedido
import com.duoc.pizzeriaapp.data.model.Repartidor
import com.duoc.pizzeriaapp.data.model.Repartidores

/** Implementación en memoria: las reglas de asignación están en la clase [Repartidores]. */
class RepartidorRepositoryImpl(private val repartidores: Repartidores) : RepartidorRepository {

    override fun listar(): List<Repartidor> = repartidores.listaRepartidores

    override fun asignar(pedido: Pedido): Boolean {
        if (pedido.estado != EstadoPedido.LISTO || repartidores.buscarDisponible() == null) {
            return false
        }
        repartidores.asignarPedido(pedido)
        return true
    }

    override fun finalizarEntrega(pedido: Pedido) {
        repartidores.finalizarEntrega(pedido)
    }
}