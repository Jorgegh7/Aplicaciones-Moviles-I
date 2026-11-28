package com.duoc.pizzeriaapp.data

import com.duoc.pizzeriaapp.data.model.Cliente
import com.duoc.pizzeriaapp.data.model.EstadoPedido
import com.duoc.pizzeriaapp.data.model.Pedido
import com.duoc.pizzeriaapp.data.model.Pizza

data class ProductoItem(
    val nombre: String,
    val precio: Int,
    val ingredientes: List<String>
)

// Repositorio: fuente de datos de la app. Guarda en memoria las listas de clientes y
// pedidos, y responde cuántos hay y quién fue el último. No sabe nada de la pantalla.
class Repositorio {
    private val clientes = mutableListOf<Cliente>()
    private val pedidos = mutableListOf<Pedido>()

    private val inventario = mapOf(
        "masa" to 20, "salsa de tomate" to 20, "queso" to 15, "pepperoni" to 10,
        "anchoas" to 5, "jamón" to 8, "piña" to 12, "mozzarella" to 10,
        "parmesano" to 6, "gorgonzola" to 5, "provolone" to 5
    )

    init {
        registrarCliente(Cliente(nombre = "Jorge", correo = "j@c.cl"))
        registrarCliente(Cliente(nombre = "Ana", correo = "a@c.cl"))

        val ejemplo = Pedido(cliente = clientes[0])
        ejemplo.agregarProducto(Pizza("Romana", 8000.0))
        ejemplo.calcularTotal()
        ejemplo.cambiarEstado(EstadoPedido.LISTO)
        registrarPedido(ejemplo)
    }

    fun productos(): List<ProductoItem> = listOf(
        ProductoItem("Pepperoni", 8500, listOf("masa", "salsa de tomate", "queso", "pepperoni")),
        ProductoItem("Napolitana", 9000, listOf("masa", "salsa de tomate", "queso", "anchoas")),
        ProductoItem("Romana", 8000, listOf("masa", "salsa de tomate", "queso", "jamón")),
        ProductoItem("Hawaiana", 8200, listOf("masa", "salsa de tomate", "queso", "piña", "jamón")),
        ProductoItem("Cuatro Quesos", 9500, listOf("masa", "mozzarella", "parmesano", "gorgonzola", "provolone"))
    )

    fun registrarCliente(cliente: Cliente) { clientes.add(cliente) }

    fun clientes(): List<Cliente> = clientes.toList()

    fun pedidos(): List<Pedido> = pedidos.toList()

    fun registrarPedido(pedido: Pedido) { pedidos.add(pedido) }

    fun totalVendido(): Double = pedidos.sumOf { it.totalPedido }

    fun totalClientes(): Int = clientes.size
    fun totalPedidos(): Int = pedidos.size
    fun ultimoCliente(): Cliente? = clientes.lastOrNull()

    fun stockDe(ingrediente: String): Int = inventario[ingrediente] ?: 0

    fun pizzasPosibles(producto: ProductoItem): Int =
        producto.ingredientes.minOf { stockDe(it) }

    // Busca un pedido y si lo encuentra guarda su indice.
    // Reemplaza el pedido de la lista con su nuevo esta LISTO
    fun marcarListo(pedido: Pedido) {
        val indice = pedidos.indexOfFirst { it.idPedido == pedido.idPedido }
        if (indice >= 0) {
            pedidos[indice] = pedido.conEstado(EstadoPedido.LISTO)
        }
    }
}