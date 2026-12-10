package com.duoc.pizzeriaapp.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.duoc.pizzeriaapp.data.model.ProductoItem
import com.duoc.pizzeriaapp.data.model.Repartidor

import com.duoc.pizzeriaapp.data.repository.ProductoRepository
import com.duoc.pizzeriaapp.data.repository.RepartidorRepository

/**
 * ViewModel de las pantallas de consulta (productos y su detalle).
 *
 * Solo lee datos: pide el menú y el inventario al repositorio y se los entrega a la vista.
 *
 * @param productoRepository fuente de los productos y del stock de ingredientes.
 */
class ConsultaViewModel(
    private val productoRepository: ProductoRepository,
    private val repartidorRepository: RepartidorRepository
) : ViewModel() {

    private val _listaProductos = MutableLiveData(productoRepository.listar())
    val listaProductos: LiveData<List<ProductoItem>> = _listaProductos

    private val _listaRepartidores = MutableLiveData(repartidorRepository.listar())

    /** Repartidores con su estado actual. */
    val listaRepartidores: LiveData<List<Repartidor>> = _listaRepartidores

    fun stockDe(ingrediente: String): Int = productoRepository.stockDe(ingrediente)

    fun pizzasPosibles(producto: ProductoItem): Int = productoRepository.pizzasPosibles(producto)
}