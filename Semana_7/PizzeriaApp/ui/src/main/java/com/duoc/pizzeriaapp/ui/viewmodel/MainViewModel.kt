package com.duoc.pizzeriaapp.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.duoc.pizzeriaapp.data.repository.ClienteRepository
import com.duoc.pizzeriaapp.data.repository.PedidoRepository

/**
 * ViewModel de la pantalla de Inicio: prepara el resumen del negocio.
 *
 * Pide los totales a los repositorios y los entrega a la vista; no calcula nada por su cuenta.
 *
 * @param clienteRepository fuente de la cantidad de clientes y del último registrado.
 * @param pedidoRepository fuente de la cantidad de pedidos y del total vendido.
 */
class MainViewModel(
    private val clienteRepository: ClienteRepository,
    private val pedidoRepository: PedidoRepository
) : ViewModel() {

    private val _totalClientes = MutableLiveData(clienteRepository.total())
    val totalClientes: LiveData<Int> = _totalClientes

    private val _totalPedidos = MutableLiveData(pedidoRepository.total())
    val totalPedidos: LiveData<Int> = _totalPedidos

    private val _ultimoCliente = MutableLiveData(clienteRepository.ultimo()?.nombre ?: "Sin clientes")
    val ultimoCliente: LiveData<String> = _ultimoCliente

    private val _totalVendido = MutableLiveData(pedidoRepository.totalVendido())
    val totalVendido: LiveData<Double> = _totalVendido

    fun actualizar() {
        _totalClientes.value = clienteRepository.total()
        _totalPedidos.value = pedidoRepository.total()
        _ultimoCliente.value = clienteRepository.ultimo()?.nombre ?: "Sin clientes"
        _totalVendido.value = pedidoRepository.totalVendido()
    }
}