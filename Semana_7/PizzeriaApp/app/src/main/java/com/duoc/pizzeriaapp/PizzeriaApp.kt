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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.duoc.pizzeriaapp.data.model.Pedido
import com.duoc.pizzeriaapp.data.model.ProductoItem
import com.duoc.pizzeriaapp.ui.components.BarraInferior
import com.duoc.pizzeriaapp.ui.components.BarraSuperior
import com.duoc.pizzeriaapp.ui.components.EscucharNotificaciones
import com.duoc.pizzeriaapp.ui.components.MenuLateral
import com.duoc.pizzeriaapp.ui.screens.SplashScreen
import com.duoc.pizzeriaapp.ui.screens.ClientesScreen
import com.duoc.pizzeriaapp.ui.screens.PedidoDetalleScreen
import com.duoc.pizzeriaapp.ui.screens.PedidosScreen
import com.duoc.pizzeriaapp.ui.screens.ProductoDetalleScreen
import com.duoc.pizzeriaapp.ui.screens.ProductosScreen
import com.duoc.pizzeriaapp.ui.screens.HomeScreen
import com.duoc.pizzeriaapp.ui.Pantallas
import com.duoc.pizzeriaapp.ui.components.Transicion
import com.duoc.pizzeriaapp.ui.theme.PizzeriaAppTheme
import com.duoc.pizzeriaapp.ui.viewmodel.ConsultaViewModel
import com.duoc.pizzeriaapp.ui.viewmodel.MainViewModel
import com.duoc.pizzeriaapp.ui.viewmodel.RegistroViewModel
import kotlinx.coroutines.launch

@Composable
fun PizzeriaApp() {
    PizzeriaAppTheme {
        var mostrarBienvenida by rememberSaveable { mutableStateOf(true) }
        var pantallaActual by rememberSaveable { mutableStateOf(Pantallas.INICIO) }
        var pedidoSeleccionado by remember { mutableStateOf<Pedido?>(null) }
        var productoSeleccionado by remember { mutableStateOf<ProductoItem?>(null) }

        if (mostrarBienvenida) {
            SplashScreen(onTerminar = { mostrarBienvenida = false })
        } else {
            val factory = ViewModelFactory(
                AppRepositorios.clienteRepository,
                AppRepositorios.pedidoRepository,
                AppRepositorios.productoRepository
            )
            val consultaViewModel: ConsultaViewModel = viewModel(factory = factory)
            val registroViewModel: RegistroViewModel = viewModel(factory = factory)
            val mainViewModel: MainViewModel = viewModel(factory = factory)
            val snackbarHostState = remember { SnackbarHostState() }
            EscucharNotificaciones(registroViewModel, snackbarHostState)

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
                LaunchedEffect(pantallaActual) {
                    if (pantallaActual == Pantallas.INICIO) mainViewModel.actualizar()
                }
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
                            HomeScreen(
                                viewModel = mainViewModel,
                                onIrAClientes = { pantallaActual = Pantallas.CLIENTES }
                            )
                        }
                        Transicion(pantallaActual == Pantallas.CLIENTES) {
                            ClientesScreen(viewModel = registroViewModel)
                        }
                        Transicion(pantallaActual == Pantallas.PRODUCTOS && productoSeleccionado == null) {
                            ProductosScreen(
                                viewModel = consultaViewModel,
                                onSeleccionar = { productoSeleccionado = it }
                            )
                        }
                        Transicion(productoSeleccionado != null) {
                            productoSeleccionado?.let {
                                ProductoDetalleScreen(
                                    producto = it,
                                    viewModel = consultaViewModel,
                                    onVolver = { productoSeleccionado = null }
                                )
                            }
                        }
                        BackHandler(enabled = productoSeleccionado != null) { productoSeleccionado = null }
                        Transicion(pantallaActual == Pantallas.PEDIDOS && pedidoSeleccionado == null) {
                            PedidosScreen(
                                viewModel = registroViewModel,
                                consultaViewModel = consultaViewModel,
                                onSeleccionar = { pedidoSeleccionado = it }
                            )
                        }
                        Transicion(pedidoSeleccionado != null) {
                            pedidoSeleccionado?.let {
                                PedidoDetalleScreen(pedido = it, onVolver = { pedidoSeleccionado = null })
                            }
                        }
                        BackHandler(enabled = pedidoSeleccionado != null) { pedidoSeleccionado = null }
                    }
                }
            }
        }
    }
}