package com.duoc.pizzeriaapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.duoc.pizzeriaapp.data.repository.ClienteRepository
import com.duoc.pizzeriaapp.data.repository.PedidoRepository
import com.duoc.pizzeriaapp.data.repository.ProductoRepository
import com.duoc.pizzeriaapp.data.repository.RepartidorRepository
import com.duoc.pizzeriaapp.ui.viewmodel.ConsultaViewModel
import com.duoc.pizzeriaapp.ui.viewmodel.MainViewModel
import com.duoc.pizzeriaapp.ui.viewmodel.RegistroViewModel

class ViewModelFactory(
    private val clienteRepository: ClienteRepository,
    private val pedidoRepository: PedidoRepository,
    private val productoRepository: ProductoRepository,
    private val repartidorRepository: RepartidorRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(MainViewModel::class.java) ->
                MainViewModel(clienteRepository, pedidoRepository) as T
            modelClass.isAssignableFrom(RegistroViewModel::class.java) ->
                RegistroViewModel(clienteRepository, pedidoRepository, repartidorRepository) as T
            modelClass.isAssignableFrom(ConsultaViewModel::class.java) ->
                ConsultaViewModel(productoRepository, repartidorRepository) as T
            else -> throw IllegalArgumentException("ViewModel desconocido: ${modelClass.name}")
        }
    }
}