package com.duoc.pizzeriaapp

import com.duoc.pizzeriaapp.data.model.Cliente
import com.duoc.pizzeriaapp.data.model.EstadoPedido
import com.duoc.pizzeriaapp.data.model.Pedido
import com.duoc.pizzeriaapp.data.model.Pizza
import com.duoc.pizzeriaapp.data.repository.ClienteRepository
import com.duoc.pizzeriaapp.data.repository.ClienteRepositoryImpl
import com.duoc.pizzeriaapp.data.repository.PedidoRepository
import com.duoc.pizzeriaapp.data.repository.PedidoRepositoryImpl
import com.duoc.pizzeriaapp.data.repository.ProductoRepository
import com.duoc.pizzeriaapp.data.repository.ProductoRepositoryImpl

/**
 * Crea los repositorios una sola vez y los comparte con todos los ViewModels, para que lo que
 * se registra en uno se vea en los demás. Es el único lugar que conoce las implementaciones.
 */
object AppRepositorios {
    val clienteRepository: ClienteRepository = ClienteRepositoryImpl()
    val pedidoRepository: PedidoRepository = PedidoRepositoryImpl()
    val productoRepository: ProductoRepository = ProductoRepositoryImpl()

    init {
        clienteRepository.registrar(Cliente(nombre = "Jorge", correo = "j@c.cl"))
        clienteRepository.registrar(Cliente(nombre = "Ana", correo = "a@c.cl"))

        val ejemplo = Pedido(cliente = clienteRepository.listar()[0])
        ejemplo.agregarProducto(Pizza("Romana", 8000.0))
        ejemplo.calcularTotal()
        ejemplo.cambiarEstado(EstadoPedido.LISTO)
        pedidoRepository.registrar(ejemplo)
    }
}