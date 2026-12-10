package com.duoc.pizzeriaapp

import android.content.Intent
import android.content.IntentFilter
import android.net.ConnectivityManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import com.duoc.pizzeriaapp.ui.Pantallas
import com.duoc.pizzeriaapp.ui.components.MarcoApp
import com.duoc.pizzeriaapp.ui.screens.HomeScreen
import com.duoc.pizzeriaapp.ui.theme.PizzeriaAppTheme
import com.duoc.pizzeriaapp.ui.viewmodel.MainViewModel

/**
 * Activity principal. Muestra [HomeScreen] dentro del marco común con la barra de navegación
 * y registra el [WifiReceiver] mientras la pantalla está visible.
 */
class MainActivity : ComponentActivity() {

    private val mainViewModel: MainViewModel by viewModels { AppRepositorios.viewModelFactory }
    private val wifiReceiver = WifiReceiver()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PizzeriaAppTheme {
                MarcoApp(
                    titulo = "Inicio",
                    pantallaActual = Pantallas.INICIO,
                    onNavegar = { navegarA(it, Pantallas.INICIO) }
                ) { padding ->
                    HomeScreen(
                        viewModel = mainViewModel,
                        onIrAPedidos = { startActivity(Intent(this, PedidosActivity::class.java)) },
                        onIrAProductos = { startActivity(Intent(this, ProductosActivity::class.java)) },
                        onIrAClientes = { startActivity(Intent(this, ClientesActivity::class.java)) },
                        onIrARepartidores = { startActivity(Intent(this, RepartidoresActivity::class.java)) },
                        logoRes = R.drawable.logo_pizzeria,
                        modifier = Modifier.padding(padding)
                    )
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        ContextCompat.registerReceiver(
            this,
            wifiReceiver,
            IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION),
            ContextCompat.RECEIVER_NOT_EXPORTED
        )
    }

    override fun onStop() {
        super.onStop()
        unregisterReceiver(wifiReceiver)
    }

    override fun onResume() {
        super.onResume()
        mainViewModel.actualizar()
    }
}