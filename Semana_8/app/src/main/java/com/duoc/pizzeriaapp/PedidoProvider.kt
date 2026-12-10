package com.duoc.pizzeriaapp

import android.content.ContentProvider
import android.content.ContentValues
import android.content.UriMatcher
import android.database.Cursor
import android.database.MatrixCursor
import android.net.Uri

/**
 * Content Provider que comparte los pedidos con otras aplicaciones, solo para lectura.
 *
 * Direcciones que atiende:
 * - `content://com.duoc.pizzeriaapp.provider/pedidos`: todos los pedidos.
 * - `content://com.duoc.pizzeriaapp.provider/pedidos/<id>`: un pedido.
 *
 * Cada fila trae: id, cliente, estado y total. Para leerlo se exige el permiso
 * declarado en el manifest.
 */
class PedidoProvider : ContentProvider() {

    companion object {
        const val AUTORIDAD = "com.duoc.pizzeriaapp.provider"
        val URI_PEDIDOS: Uri = Uri.parse("content://$AUTORIDAD/pedidos")

        private const val PEDIDOS = 1
        private const val PEDIDO_ID = 2
    }

    // Reconoce qué dirección pidió la otra app
    private val reconocedor = UriMatcher(UriMatcher.NO_MATCH).apply {
        addURI(AUTORIDAD, "pedidos", PEDIDOS)
        addURI(AUTORIDAD, "pedidos/*", PEDIDO_ID)
    }

    override fun onCreate(): Boolean = true

    override fun query(
        uri: Uri,
        projection: Array<out String>?,
        selection: String?,
        selectionArgs: Array<out String>?,
        sortOrder: String?
    ): Cursor {
        val cursor = MatrixCursor(arrayOf("id", "cliente", "estado", "total"))
        val pedidos = AppRepositorios.pedidoRepository.listar()

        val elegidos = when (reconocedor.match(uri)) {
            PEDIDOS -> pedidos
            PEDIDO_ID -> pedidos.filter { it.idPedido == uri.lastPathSegment }
            else -> throw IllegalArgumentException("Dirección desconocida: $uri")
        }

        elegidos.forEach {
            cursor.addRow(arrayOf(it.idPedido, it.cliente.nombre, it.estado.texto, it.totalPedido))
        }
        return cursor
    }

    override fun getType(uri: Uri): String? = when (reconocedor.match(uri)) {
        PEDIDOS -> "vnd.android.cursor.dir/vnd.$AUTORIDAD.pedido"
        PEDIDO_ID -> "vnd.android.cursor.item/vnd.$AUTORIDAD.pedido"
        else -> null
    }

    // El provider es de solo lectura: no se puede agregar, modificar ni borrar
    override fun insert(uri: Uri, values: ContentValues?): Uri? = null
    override fun update(uri: Uri, values: ContentValues?, selection: String?, selectionArgs: Array<out String>?): Int = 0
    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<out String>?): Int = 0
}