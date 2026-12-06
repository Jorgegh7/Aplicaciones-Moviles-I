package com.duoc.pizzeriaapp.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.map
import androidx.lifecycle.viewModelScope

import com.duoc.pizzeriaapp.data.model.Cliente
import com.duoc.pizzeriaapp.data.model.Pedido
import com.duoc.pizzeriaapp.data.model.Pizza
import com.duoc.pizzeriaapp.data.model.ProductoItem
import com.duoc.pizzeriaapp.data.repository.ClienteRepository
import com.duoc.pizzeriaapp.data.repository.PedidoRepository
import com.duoc.pizzeriaapp.utils.esNombreValido
import com.duoc.pizzeriaapp.utils.formatearPrecio
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * ViewModel de las pantallas de clientes y pedidos.
 *
 * Registra clientes y pedidos a través de los repositorios, mantiene el borrador del pedido
 * (productos agregados y subtotal) y simula la preparación con una barra de progreso.
 * Además avisa a la vista cuando hay un mensaje que mostrar.
 *
 * @param clienteRepository donde se guardan y consultan los clientes.
 * @param pedidoRepository donde se guardan y consultan los pedidos.
 */
class RegistroViewModel(
    private val clienteRepository: ClienteRepository,
    private val pedidoRepository: PedidoRepository
) : ViewModel() {

    private val _listaClientes = MutableLiveData(clienteRepository.listar())
    val listaClientes: LiveData<List<Cliente>> = _listaClientes

    private val _listaPedidos = MutableLiveData(pedidoRepository.listar())
    val listaPedidos: LiveData<List<Pedido>> = _listaPedidos

    private val _mensaje = MutableLiveData<String?>(null)
    val mensaje: LiveData<String?> = _mensaje

    private val _preparando = MutableLiveData(false)
    val preparando: LiveData<Boolean> = _preparando

    private val _progreso = MutableLiveData(0f)
    val progreso: LiveData<Float> = _progreso

    private val _productosAgregados = MutableLiveData<List<ProductoItem>>(emptyList())
    val productosAgregados: LiveData<List<ProductoItem>> = _productosAgregados

    val subtotal: LiveData<Int> = _productosAgregados.map { lista -> lista.sumOf { it.precio } }

    fun agregarProducto(producto: ProductoItem) {
        _productosAgregados.value = _productosAgregados.value.orEmpty() + producto
    }

    fun mensajeMostrado() {
        _mensaje.value = null
    }

    fun registrarCliente(nombre: String) {
        val correo = nombre.replace(" ", "").lowercase() + "@c.cl"
        clienteRepository.registrar(Cliente(nombre = nombre, correo = correo))
        actualizar()
    }

    fun nombreValido(nombre: String): Boolean = esNombreValido(nombre)
    fun registrarPedido(cliente: Cliente, productos: List<ProductoItem>) {
        _productosAgregados.value = emptyList()
        val pedido = Pedido(cliente = cliente)
        productos.forEach { pedido.agregarProducto(Pizza(it.nombre, it.precio.toDouble())) }
        pedido.calcularTotal()
        pedidoRepository.registrar(pedido)

        val descuento = pedido.calcularMontoDescuento()
        _mensaje.value = if (descuento > 0) {
            "Pedido registrado. Descuento de aniversario: -${formatearPrecio(descuento)}"
        } else {
            "Pedido registrado"
        }
        actualizar()

        viewModelScope.launch {
            _preparando.value = true
            for (paso in 1..10) {
                delay(500)
                _progreso.value = paso / 10f
            }
            pedidoRepository.marcarListo(pedido)
            _preparando.value = false
            _progreso.value = 0f
            _mensaje.value = "Pedido listo para ${cliente.nombre}"
            actualizar()
        }
    }

    private fun actualizar() {
        _listaClientes.value = clienteRepository.listar()
        _listaPedidos.value = pedidoRepository.listar()
    }
}