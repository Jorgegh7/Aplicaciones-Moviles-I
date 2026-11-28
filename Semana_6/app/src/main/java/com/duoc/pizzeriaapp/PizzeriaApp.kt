package com.duoc.pizzeriaapp

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.duoc.pizzeriaapp.data.ProductoItem
import com.duoc.pizzeriaapp.data.model.Pedido
import com.duoc.pizzeriaapp.ui.BarraInferior
import com.duoc.pizzeriaapp.ui.BarraSuperior
import com.duoc.pizzeriaapp.ui.EscucharNotificaciones
import com.duoc.pizzeriaapp.ui.MenuLateral
import com.duoc.pizzeriaapp.ui.PantallaBienvenida
import com.duoc.pizzeriaapp.ui.PantallaClientes
import com.duoc.pizzeriaapp.ui.PantallaPedidoDetalle
import com.duoc.pizzeriaapp.ui.PantallaPedidos
import com.duoc.pizzeriaapp.ui.PantallaProductoDetalle
import com.duoc.pizzeriaapp.ui.PantallaProductos
import com.duoc.pizzeriaapp.ui.PantallaResumen
import com.duoc.pizzeriaapp.ui.Pantallas
import com.duoc.pizzeriaapp.ui.ResumenViewModel
import com.duoc.pizzeriaapp.ui.Transicion
import com.duoc.pizzeriaapp.ui.theme.PizzeriaAppTheme
import kotlinx.coroutines.launch

@Composable
fun PizzeriaApp() {
    PizzeriaAppTheme {
        var mostrarBienvenida by rememberSaveable { mutableStateOf(true) }
        var pantallaActual by rememberSaveable { mutableStateOf(Pantallas.INICIO) }
        var pedidoSeleccionado by remember { mutableStateOf<Pedido?>(null) }
        var productoSeleccionado by remember { mutableStateOf<ProductoItem?>(null) }

        if (mostrarBienvenida) {
            PantallaBienvenida(onTerminar = { mostrarBienvenida = false })
        } else {
            val resumenViewModel: ResumenViewModel = viewModel()
            val snackbarHostState = remember { SnackbarHostState() }
            EscucharNotificaciones(resumenViewModel, snackbarHostState)

            // Estado del drawer y un alcance para abrirlo y cerrarlo
            val drawerState = rememberDrawerState(DrawerValue.Closed)
            val scope = rememberCoroutineScope()

            // Una sola función de navegación para los tres menús
            val navegar: (Pantallas) -> Unit = {
                pantallaActual = it
                pedidoSeleccionado = null
                productoSeleccionado = null
            }

            // El drawer envuelve a el Scaffold
            MenuLateral(
                drawerState = drawerState,
                pantallaActual = pantallaActual,
                onSeleccionar = {
                    navegar(it)
                    scope.launch { drawerState.close() }
                }
            ) {
                Scaffold(
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        BarraSuperior(
                            onAbrirMenu = { scope.launch { drawerState.open() } },
                            onSeleccionar = navegar
                        )
                    },
                    bottomBar = {
                        BarraInferior(
                            pantallaActual = pantallaActual,
                            onSeleccionar = navegar
                        )
                    }
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        Transicion(pantallaActual == Pantallas.INICIO) {
                            PantallaResumen(
                                viewModel = resumenViewModel,
                                onIrAClientes = { pantallaActual = Pantallas.CLIENTES }
                            )
                        }
                        Transicion(pantallaActual == Pantallas.CLIENTES) {
                            PantallaClientes(viewModel = resumenViewModel)
                        }
                        Transicion(pantallaActual == Pantallas.PRODUCTOS && productoSeleccionado == null) {
                            PantallaProductos(
                                viewModel = resumenViewModel,
                                onSeleccionar = { productoSeleccionado = it }
                            )
                        }
                        Transicion(productoSeleccionado != null) {
                            productoSeleccionado?.let {
                                PantallaProductoDetalle(
                                    producto = it,
                                    viewModel = resumenViewModel,
                                    onVolver = { productoSeleccionado = null }
                                )
                            }
                        }
                        BackHandler(enabled = productoSeleccionado != null) { productoSeleccionado = null }
                        Transicion(pantallaActual == Pantallas.PEDIDOS && pedidoSeleccionado == null) {
                            PantallaPedidos(
                                viewModel = resumenViewModel,
                                onSeleccionar = { pedidoSeleccionado = it }
                            )
                        }
                        Transicion(pedidoSeleccionado != null) {
                            pedidoSeleccionado?.let {
                                PantallaPedidoDetalle(pedido = it, onVolver = { pedidoSeleccionado = null })
                            }
                        }
                        BackHandler(enabled = pedidoSeleccionado != null) { pedidoSeleccionado = null }
                    }
                }
            }
        }
    }
}