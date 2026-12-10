package com.duoc.pizzeriaapp.data.model

/**
 * Estados por los que pasa un pedido.
 *
 * El flujo normal es PREPARACION -> LISTO -> DESPACHO -> ENTREGADO. Un pedido también puede
 * cancelarse, salvo que ya esté entregado.
 *
 * @param texto nombre legible del estado, para mostrar en pantalla.
 */
enum class EstadoPedido(val texto: String) {
    PREPARACION("En preparación"),
    LISTO("Listo"),
    DESPACHO("En camino"),
    ENTREGADO("Entregado"),
    CANCELADO("Cancelado");

    /** Siguiente estado del flujo normal, o null si el pedido ya no puede avanzar. */
    fun siguiente(): EstadoPedido? = when (this) {
        PREPARACION -> LISTO
        LISTO -> DESPACHO
        DESPACHO -> ENTREGADO
        ENTREGADO, CANCELADO -> null
    }

    /** Indica si el pedido todavía se puede cancelar. */
    fun puedeCancelarse(): Boolean = this == PREPARACION || this == LISTO
}