package com.duoc.pizzeriaapp.data.repository

import com.duoc.pizzeriaapp.data.model.EstadoPedido
import com.duoc.pizzeriaapp.data.model.Pedido

/**
 * Contrato para guardar y consultar pedidos.
 *
 * Igual que [ClienteRepository], los ViewModels dependen de esta interfaz y no de cómo se
 * guardan los datos.
 */
interface PedidoRepository {
    fun registrar(pedido: Pedido)
    fun listar(): List<Pedido>
    fun total(): Int
    fun totalVendido(): Double
    fun marcarListo(pedido: Pedido)

    fun cambiarEstado(pedido: Pedido, nuevoEstado: EstadoPedido)
}