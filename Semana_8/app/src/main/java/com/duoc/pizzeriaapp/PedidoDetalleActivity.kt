package com.duoc.pizzeriaapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.duoc.pizzeriaapp.ui.components.BarraTitulo
import com.duoc.pizzeriaapp.ui.screens.PedidoDetalleScreen
import com.duoc.pizzeriaapp.ui.theme.PizzeriaAppTheme
import com.duoc.pizzeriaapp.ui.viewmodel.RegistroViewModel

/**
 * Activity del detalle de un pedido. Recibe el id del pedido en el intent con que se la abre
 * ([EXTRA_ID_PEDIDO]), lo busca a través del ViewModel y muestra [PedidoDetalleScreen].
 */
class PedidoDetalleActivity : ComponentActivity() {

    companion object {
        /** Nombre del dato que viaja en el intent: el id del pedido a mostrar. */
        const val EXTRA_ID_PEDIDO = "id_pedido"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val idPedido = intent.getStringExtra(EXTRA_ID_PEDIDO) ?: intent.data?.lastPathSegment
        setContent {
            PizzeriaAppTheme {
                val registroViewModel: RegistroViewModel =
                    viewModel(factory = AppRepositorios.viewModelFactory)
                val pedido = idPedido?.let { registroViewModel.buscarPedido(it) }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = { BarraTitulo("Detalle del pedido", onVolver = { finish() }) }
                ) { padding ->
                    if (pedido != null) {
                        PedidoDetalleScreen(
                            pedido = pedido,
                            onVolver = { finish() },
                            modifier = Modifier.padding(padding),
                            onCompartir = {
                                val envio = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_SUBJECT, "Pedido Pizzería Di Lorenzo")
                                    putExtra(Intent.EXTRA_TEXT, registroViewModel.resumenParaCompartir(pedido))
                                }
                                startActivity(Intent.createChooser(envio, "Compartir pedido con"))
                            },
                        )
                    } else {
                        Text("Pedido no encontrado", modifier = Modifier.padding(padding))
                    }
                }
            }
        }
    }
}