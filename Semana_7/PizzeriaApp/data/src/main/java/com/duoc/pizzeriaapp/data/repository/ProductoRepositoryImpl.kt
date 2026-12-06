package com.duoc.pizzeriaapp.data.repository

import com.duoc.pizzeriaapp.data.model.ProductoItem

class ProductoRepositoryImpl : ProductoRepository {

    private val inventario = mapOf(
        "masa" to 20, "salsa de tomate" to 20, "queso" to 15, "pepperoni" to 10,
        "anchoas" to 5, "jamón" to 8, "piña" to 12, "mozzarella" to 10,
        "parmesano" to 6, "gorgonzola" to 5, "provolone" to 5
    )

    private val productos = listOf(
        ProductoItem("Pepperoni", 8500, listOf("masa", "salsa de tomate", "queso", "pepperoni")),
        ProductoItem("Napolitana", 9000, listOf("masa", "salsa de tomate", "queso", "anchoas")),
        ProductoItem("Romana", 8000, listOf("masa", "salsa de tomate", "queso", "jamón")),
        ProductoItem("Hawaiana", 8200, listOf("masa", "salsa de tomate", "queso", "piña", "jamón")),
        ProductoItem(
            "Cuatro Quesos",
            9500,
            listOf("masa", "mozzarella", "parmesano", "gorgonzola", "provolone")
        )
    )

    override fun listar(): List<ProductoItem> = productos

    override fun stockDe(ingrediente: String): Int = inventario[ingrediente] ?: 0

    override fun pizzasPosibles(producto: ProductoItem): Int =
        producto.ingredientes.minOf { stockDe(it) }
}