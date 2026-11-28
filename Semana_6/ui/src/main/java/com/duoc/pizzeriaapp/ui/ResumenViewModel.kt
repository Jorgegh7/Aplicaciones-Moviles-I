package com.duoc.pizzeriaapp.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.duoc.pizzeriaapp.data.ProductoItem
import com.duoc.pizzeriaapp.data.Repositorio
import com.duoc.pizzeriaapp.data.model.Cliente
import com.duoc.pizzeriaapp.data.model.EstadoPedido
import com.duoc.pizzeriaapp.data.model.Pedido
import com.duoc.pizzeriaapp.data.model.Pizza
import com.duoc.pizzeriaapp.utils.formatearPrecio
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// ViewModel: intermediario entre el Repositorio y la pantalla. Lee los datos, los expone
// como LiveData (solo lectura) y avisa a la pantalla cuando cambian. Sobrevive a giros de pantalla.
class ResumenViewModel : ViewModel() {
    private val repositorio = Repositorio()

    private val _totalClientes = MutableLiveData(repositorio.totalClientes())
    private val _totalPedidos = MutableLiveData(repositorio.totalPedidos())
    private val _ultimoCliente = MutableLiveData(repositorio.ultimoCliente()?.nombre ?: "Sin clientes")
    private val _listaClientes = MutableLiveData(repositorio.clientes())
    private val _listaPedidos = MutableLiveData(repositorio.pedidos())
    private  val _listaProductos = MutableLiveData(repositorio.productos())
    private val _totalVendido = MutableLiveData(repositorio.totalVendido())
    private val _mensaje = MutableLiveData<String?>(null)
    private val _preparando = MutableLiveData(false)
    private val _progreso = MutableLiveData(0f)

    val totalClientes: LiveData<Int> = _totalClientes
    val totalPedidos: LiveData<Int> = _totalPedidos
    val ultimoCliente: LiveData<String> = _ultimoCliente

    val listaClientes: LiveData<List<Cliente>> = _listaClientes
    val listaPedidos: LiveData<List<Pedido>> = _listaPedidos
    val listaProductos: LiveData<List<ProductoItem>> = _listaProductos
    val totalVendido: LiveData<Double> = _totalVendido
    val mensaje: LiveData<String?> = _mensaje

    val preparando: LiveData<Boolean> = _preparando
    val progreso: LiveData<Float> = _progreso

    fun registrarCliente(nombre: String) {
        repositorio.registrarCliente(Cliente(nombre = nombre, correo = "$nombre@c.cl"))
        actualizar()
    }

    /**
     * Registra un pedido con los productos indicados y simula su preparación.
     *
     * Al registrarlo publica una notificación que informa el descuento de aniversario, si
     * corresponde. Después simula 5 segundos de preparación avanzando la barra de progreso y,
     * al terminar, marca el pedido como listo y publica la notificación "Pedido listo".
     *
     * El tiempo de preparación es una simulación, los datos están en memoria.
     *
     * @param cliente cliente que hace el pedido.
     * @param productos productos del pedido; uno repetido cuenta como una unidad más.
     */
    fun registrarPedido(cliente: Cliente, productos: List<ProductoItem>) {
        val pedido = Pedido(cliente = cliente)
        productos.forEach { pedido.agregarProducto(Pizza(it.nombre, it.precio.toDouble())) }
        pedido.calcularTotal()
        repositorio.registrarPedido(pedido)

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
            repositorio.marcarListo(pedido)
            _preparando.value = false
            _progreso.value = 0f
            _mensaje.value = "Pedido listo para ${cliente.nombre}"
            actualizar()
        }
    }

    fun stockDe(ingrediente: String): Int = repositorio.stockDe(ingrediente)
    fun pizzasPosibles(producto: ProductoItem): Int = repositorio.pizzasPosibles(producto)

    fun mensajeMostrado() {
        _mensaje.value = null
    }

    // Vuelve a leer todos los datos del repositorio y los publica, para que las pantallas se actualicen.
    private fun actualizar() {
        _totalClientes.value = repositorio.totalClientes()
        _totalPedidos.value = repositorio.totalPedidos()
        _ultimoCliente.value = repositorio.ultimoCliente()?.nombre ?: "Sin clientes"
        _listaClientes.value = repositorio.clientes()
        _listaPedidos.value = repositorio.pedidos()
        _totalVendido.value = repositorio.totalVendido()
    }
}