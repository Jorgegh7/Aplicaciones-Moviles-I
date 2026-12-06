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

    override fun totalVendido(): Double = pedidos.sumOf { it.totalPedido }

    override fun marcarListo(pedido: Pedido) {
        val indice = pedidos.indexOfFirst { it.idPedido == pedido.idPedido }
        if (indice >= 0) {
            pedidos[indice] = pedido.conEstado(EstadoPedido.LISTO)
        }
    }
}