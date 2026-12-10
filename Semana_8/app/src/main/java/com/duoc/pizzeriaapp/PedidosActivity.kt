package com.duoc.pizzeriaapp

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.duoc.pizzeriaapp.ui.Pantallas
import com.duoc.pizzeriaapp.ui.components.EscucharNotificaciones
import com.duoc.pizzeriaapp.ui.components.MarcoApp
import com.duoc.pizzeriaapp.ui.screens.PedidosScreen
import com.duoc.pizzeriaapp.ui.theme.PizzeriaAppTheme
import com.duoc.pizzeriaapp.ui.viewmodel.ConsultaViewModel
import com.duoc.pizzeriaapp.ui.viewmodel.RegistroViewModel

/**
 * Activity de pedidos. Muestra [PedidosScreen] dentro del marco común con la barra de navegación,
 * pide el permiso de notificaciones, lanza el [PedidoService] cuando hay un aviso
 * y exporta los pedidos leyendo el [PedidoProvider].
 */
class PedidosActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PizzeriaAppTheme {
                val registroViewModel: RegistroViewModel =
                    viewModel(factory = AppRepositorios.viewModelFactory)
                val consultaViewModel: ConsultaViewModel =
                    viewModel(factory = AppRepositorios.viewModelFactory)
                val snackbarHostState = remember { SnackbarHostState() }

                EscucharNotificaciones(registroViewModel, snackbarHostState)

                // Permiso de notificaciones (Android 13+)
                val pedirPermiso = rememberLauncherForActivityResult(
                    ActivityResultContracts.RequestPermission()
                ) { }
                LaunchedEffect(Unit) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                        ContextCompat.checkSelfPermission(
                            this@PedidosActivity, Manifest.permission.POST_NOTIFICATIONS
                        ) != PackageManager.PERMISSION_GRANTED
                    ) {
                        pedirPermiso.launch(Manifest.permission.POST_NOTIFICATIONS)
                    }
                }

                // Cuando el ViewModel deja un aviso, se lo pasamos al Service
                val aviso = registroViewModel.aviso.observeAsState()
                LaunchedEffect(aviso.value) {
                    aviso.value?.let {
                        val intent = Intent(this@PedidosActivity, PedidoService::class.java)
                            .putExtra(PedidoService.EXTRA_CLIENTE, it.cliente)
                            .putExtra(PedidoService.EXTRA_MENSAJE, it.mensaje)
                        ContextCompat.startForegroundService(this@PedidosActivity, intent)
                        registroViewModel.avisoEnviado()
                    }
                }

                MarcoApp(
                    titulo = "Pedidos",
                    pantallaActual = Pantallas.PEDIDOS,
                    onNavegar = { navegarA(it, Pantallas.PEDIDOS) },
                    snackbarHost = { SnackbarHost(snackbarHostState) }
                ) { padding ->
                    PedidosScreen(
                        viewModel = registroViewModel,
                        consultaViewModel = consultaViewModel,
                        onSeleccionar = { pedido ->
                            startActivity(
                                Intent(this@PedidosActivity, PedidoDetalleActivity::class.java)
                                    .putExtra(PedidoDetalleActivity.EXTRA_ID_PEDIDO, pedido.idPedido)
                            )
                        },
                        modifier = Modifier.padding(padding),
                        onExportar = { exportarPedidos() }
                    )
                }
            }
        }
    }

    /** Lee los pedidos desde el [PedidoProvider] y los comparte como texto. */
    private fun exportarPedidos() {
        val texto = StringBuilder()
        contentResolver.query(PedidoProvider.URI_PEDIDOS, null, null, null, null)?.use { c ->
            while (c.moveToNext()) {
                texto.append(c.getString(c.getColumnIndexOrThrow("id"))).append(';')
                    .append(c.getString(c.getColumnIndexOrThrow("cliente"))).append(';')
                    .append(c.getString(c.getColumnIndexOrThrow("estado"))).append(';')
                    .append(c.getString(c.getColumnIndexOrThrow("total"))).append('\n')
            }
        }
        val compartir = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, texto.toString())
        }
        startActivity(Intent.createChooser(compartir, "Exportar pedidos"))
    }
}