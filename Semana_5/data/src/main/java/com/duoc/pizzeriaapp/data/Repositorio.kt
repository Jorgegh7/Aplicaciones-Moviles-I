package com.duoc.pizzeriaapp.data

import com.duoc.pizzeriaapp.data.model.Cliente
import com.duoc.pizzeriaapp.data.model.Pedido

// Repositorio: fuente de datos de la app. Guarda en memoria las listas de clientes y
// pedidos, y responde cuántos hay y quién fue el último. No sabe nada de la pantalla.
class Repositorio {
    private val clientes = mutableListOf<Cliente>()
    private val pedidos = mutableListOf<Pedido>()

    init {
        registrarCliente(Cliente(nombre = "Jorge", correo = "j@c.cl"))
        registrarCliente(Cliente(nombre = "Ana", correo = "a@c.cl"))
        registrarPedido(Pedido(cliente = clientes[0]))
    }

    fun registrarCliente(cliente: Cliente) {
        clientes.add(cliente)
    }

    fun registrarPedido(pedido: Pedido) {
        pedidos.add(pedido)
    }

    fun totalClientes(): Int = clientes.size
    fun totalPedidos(): Int = pedidos.size
    fun ultimoCliente(): Cliente? = clientes.lastOrNull()
}