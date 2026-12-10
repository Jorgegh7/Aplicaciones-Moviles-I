package com.duoc.pizzeriaapp.data.repository

import com.duoc.pizzeriaapp.data.model.ProductoItem

/**
 * Contrato para consultar el menú de pizzas y el inventario de ingredientes.
 *
 * Solo permite consultar: la app no modifica productos ni stock.
 */
interface ProductoRepository {
    fun listar(): List<ProductoItem>
    fun stockDe(ingrediente: String): Int
    fun pizzasPosibles(producto: ProductoItem): Int
}