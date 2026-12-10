package com.duoc.pizzeriaapp.data.repository

import com.duoc.pizzeriaapp.data.model.EstadoPedido
import com.duoc.pizzeriaapp.data.model.Pedido

class PedidoRepositoryImpl : PedidoRepository {
    private val pedidos = mutableListOf<Pedido>()

    override fun registrar(pedido: Pedido) {
        pedidos.add(pedido)
    }

    override fun listar(): List<Pedido> = pedidos.toList()

    override fun total(): Int = pedidos.size

    override fun totalVendido(): Double =
        pedidos.filter { it.estado != EstadoPedido.CANCELADO }.sumOf { it.totalPedido }
    override fun cambiarEstado(pedido: Pedido, nuevoEstado: EstadoPedido) {
        val indice = pedidos.indexOfFirst { it.idPedido == pedido.idPedido }
        if (indice >= 0) pedidos[indice] = pedidos[indice].conEstado(nuevoEstado)
    }

    override fun marcarListo(pedido: Pedido) {
        val actual = pedidos.firstOrNull { it.idPedido == pedido.idPedido }
        if (actual?.estado == EstadoPedido.PREPARACION) {
            cambiarEstado(pedido, EstadoPedido.LISTO)
        }
    }
}