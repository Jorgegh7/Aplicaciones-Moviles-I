package com.duoc.pizzeriaapp.data.repository

import com.duoc.pizzeriaapp.data.model.Cliente

/**
 * Contrato para guardar y consultar clientes.
 *
 * Los ViewModels dependen de esta interfaz y no de su implementación, así se puede cambiar
 * dónde se guardan los datos (memoria, base de datos) sin tocar la presentación.
 */
interface ClienteRepository {

    fun registrar(cliente: Cliente)
    fun listar(): List<Cliente>
    fun total(): Int
    fun ultimo(): Cliente?
}