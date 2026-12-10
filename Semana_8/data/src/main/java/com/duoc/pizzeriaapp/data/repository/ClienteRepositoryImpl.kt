package com.duoc.pizzeriaapp.data.repository

import com.duoc.pizzeriaapp.data.model.Cliente

class ClienteRepositoryImpl : ClienteRepository {
    private val clientes = mutableListOf<Cliente>()

    override fun registrar(cliente: Cliente) {
        clientes.add(cliente)
    }

    override fun listar(): List<Cliente> = clientes.toList()

    override fun total(): Int = clientes.size

    override fun ultimo(): Cliente? = clientes.lastOrNull()
}