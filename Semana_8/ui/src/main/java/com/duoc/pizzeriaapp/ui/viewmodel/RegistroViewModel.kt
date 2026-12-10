package com.duoc.pizzeriaapp.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.map
import androidx.lifecycle.viewModelScope

import com.duoc.pizzeriaapp.data.model.Cliente
import com.duoc.pizzeriaapp.data.model.EstadoPedido
import com.duoc.pizzeriaapp.data.model.Pedido
import com.duoc.pizzeriaapp.data.model.Pizza
import com.duoc.pizzeriaapp.data.model.ProductoItem
import com.duoc.pizzeriaapp.data.repository.ClienteRepository
import com.duoc.pizzeriaapp.data.repository.PedidoRepository
import com.duoc.pizzeriaapp.data.repository.RepartidorRepository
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
    private val pedidoRepository: PedidoRepository,
    private val repartidorRepository: RepartidorRepository
) : ViewModel() {

    private val _listaClientes = MutableLiveData(clienteRepository.listar())
    val listaClientes: LiveData<List<Cliente>> = _listaClientes

    private val _listaPedidos = MutableLiveData(pedidoRepository.listar())
    val listaPedidos: LiveData<List<Pedido>> = _listaPedidos

    private val _mensaje = MutableLiveData<String?>(null)
    val mensaje: LiveData<String?> = _mensaje

    private val _aviso = MutableLiveData<AvisoPedido?>()

    /** Aviso que la vista debe mostrar como notificación, o null si no hay ninguno pendiente. */
    val aviso: LiveData<AvisoPedido?> = _aviso

    /** Marca el aviso como ya enviado, para que no se repita. */
    fun avisoEnviado() {
        _aviso.value = null
    }
    private val _preparando = MutableLiveData(false)
    val preparando: LiveData<Boolean> = _preparando

    private val _progreso = MutableLiveData(0f)
    val progreso: LiveData<Float> = _progreso

    private val _productosAgregados = MutableLiveData<List<ProductoItem>>(emptyList())
    val productosAgregados: LiveData<List<ProductoItem>> = _productosAgregados

    val subtotal: LiveData<Int> = _productosAgregados.map { lista -> lista.sumOf { it.precio } }

    /** Productos del borrador agrupados, con la cantidad de unidades de cada uno. */
    val lineasPedido: LiveData<List<Pair<ProductoItem, Int>>> =
        _productosAgregados.map { lista -> lista.groupingBy { it }.eachCount().toList() }

    /** Indica si el texto es un número entero entre 1 y el máximo disponible. */
    fun cantidadValida(texto: String, maximo: Int): Boolean = texto.toIntOrNull() in 1..maximo


    fun agregarProducto(producto: ProductoItem, cantidad: Int = 1) {
        _productosAgregados.value = _productosAgregados.value.orEmpty() + List(cantidad) { producto }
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

    /** Busca un pedido por su id, o devuelve null si no existe. */
    fun buscarPedido(id: String): Pedido? = pedidoRepository.listar().firstOrNull { it.idPedido == id }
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

    /**
     * Avanza el pedido al siguiente estado del flujo. Al despacharlo asigna un repartidor
     * disponible; al entregarlo lo libera. Si pasa a En camino o Entregado, deja un aviso
     * pendiente para el cliente.
     */
    fun avanzarEstado(pedido: Pedido) {
        val siguiente = pedido.estado.siguiente() ?: return

        when (siguiente) {
            EstadoPedido.DESPACHO -> {
                if (!repartidorRepository.asignar(pedido)) {
                    _mensaje.value = "No hay repartidores disponibles"
                    return
                }
            }
            EstadoPedido.ENTREGADO -> repartidorRepository.finalizarEntrega(pedido)
            else -> Unit
        }
        pedidoRepository.cambiarEstado(pedido, siguiente)

        val mensaje = when (siguiente) {
            EstadoPedido.DESPACHO -> "Tu pedido va en camino con ${pedido.repartidor?.nombre}"
            EstadoPedido.ENTREGADO -> "Tu pedido llegó"
            else -> null
        }
        if (mensaje != null) _aviso.value = AvisoPedido(pedido.cliente.nombre, mensaje)

        actualizar()
    }

    /** Cancela el pedido, siempre que todavía se pueda cancelar. */
    fun cancelarPedido(pedido: Pedido) {
        if (!pedido.estado.puedeCancelarse()) return
        pedidoRepository.cambiarEstado(pedido, EstadoPedido.CANCELADO)
        actualizar()
    }

    /** Arma el texto de un pedido para compartirlo con otra app. */
    fun resumenParaCompartir(pedido: Pedido): String {
        val lineas = pedido.productos.groupBy { it.nombre }
            .map { (nombre, unidades) -> "- $nombre x${unidades.size}" }
            .joinToString("\n")
        return "Pizzería Di Lorenzo\n" +
                "Pedido de ${pedido.cliente.nombre}\n" +
                "Estado: ${pedido.estado.texto}\n" +
                "$lineas\n" +
                "Total: ${formatearPrecio(pedido.totalPedido)}\n" +
                "Ver pedido: pizzeria://pedido/${pedido.idPedido}"
    }

    private fun actualizar() {
        _listaClientes.value = clienteRepository.listar()
        _listaPedidos.value = pedidoRepository.listar()
    }
}