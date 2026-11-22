package com.duoc.pizzeriaapp.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.duoc.pizzeriaapp.data.Repositorio
import com.duoc.pizzeriaapp.data.model.Cliente
import com.duoc.pizzeriaapp.data.model.Pedido

// ViewModel: intermediario entre el Repositorio y la pantalla. Lee los datos, los expone
// como LiveData (solo lectura) y avisa a la pantalla cuando cambian. Sobrevive a giros de pantalla.
class ResumenViewModel : ViewModel() {
    private val repositorio = Repositorio()

    private val _totalClientes = MutableLiveData(repositorio.totalClientes())
    private val _totalPedidos = MutableLiveData(repositorio.totalPedidos())
    private val _ultimoCliente = MutableLiveData(repositorio.ultimoCliente()?.nombre ?: "Sin clientes")

    val totalClientes: LiveData<Int> = _totalClientes
    val totalPedidos: LiveData<Int> = _totalPedidos
    val ultimoCliente: LiveData<String> = _ultimoCliente

    fun registrarCliente(nombre: String) {
        repositorio.registrarCliente(Cliente(nombre = nombre, correo = "$nombre@c.cl"))
        actualizar()
    }

    fun registrarPedido() {
        val cliente = repositorio.ultimoCliente() ?: return
        repositorio.registrarPedido(Pedido(cliente = cliente))
        actualizar()
    }

    private fun actualizar() {
        _totalClientes.value = repositorio.totalClientes()
        _totalPedidos.value = repositorio.totalPedidos()
        _ultimoCliente.value = repositorio.ultimoCliente()?.nombre ?: "Sin clientes"
    }
}