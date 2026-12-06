# Pizzería Di Lorenzo – Semana 7

App Android en Kotlin y Jetpack Compose para gestionar clientes, productos y pedidos de una pizzería.
En esta semana se reestructuró con **MVVM**, aplicando los principios **SOLID** y **KISS**.

- **Curso:** Desarrollo de Aplicaciones Móviles (PMY2201), Duoc UC Online
- **Autor:** Jorge Gallardo Heck
- **Paquete:** `com.duoc.pizzeriaapp`

---

## 1. Estructura del proyecto

Cuatro módulos, cada uno con una responsabilidad:

```
PizzeriaApp
├── app     → arma la aplicación (MainActivity, PizzeriaApp, ViewModelFactory, AppRepositorios)
├── data    → MODELO
│   ├── model        Cliente, Pedido, Pizza, ProductoItem y sus reglas (descuento, total)
│   └── repository   interfaces (ClienteRepository, PedidoRepository, ProductoRepository)
│                    y sus implementaciones (…Impl)
├── ui      → VISTA y VIEWMODEL
│   ├── viewmodel    MainViewModel, RegistroViewModel, ConsultaViewModel
│   ├── screens      HomeScreen, ClientesScreen, ProductosScreen, ProductoDetalleScreen,
│   │                PedidosScreen, PedidoDetalleScreen, SplashScreen
│   ├── components   BarraSuperior, BarraInferior, MenuLateral, Selector, Transicion, Notificaciones
│   └── Pantallas    lista de destinos de la navegación
└── utils   → funciones de apoyo (Validaciones, Formatos)
```

## 2. MVVM: quién es quién

| Capa | Qué es en la app | Dónde está |
|------|------------------|------------|
| **Modelo** | Clases de negocio y repositorios | módulo `data` |
| **ViewModel** | Prepara los datos para la pantalla y reacciona a sus acciones | `ui/viewmodel` |
| **Vista** | Pantallas en Compose que solo dibujan | `ui/screens` y `ui/components` |

Flujo de datos:

```
Vista (Compose) → ViewModel → Repositorio (interfaz) → Modelo
        ↑              │
        └── LiveData ──┘   (la vista observa y se redibuja)
```

La vista nunca toca un repositorio y el ViewModel nunca conoce una pantalla.

### Los tres ViewModels

| ViewModel | Pantallas que atiende | Responsabilidad |
|-----------|----------------------|-----------------|
| `MainViewModel` | Inicio | Totales del negocio: clientes, pedidos, último cliente y total vendido |
| `RegistroViewModel` | Clientes y Pedidos | Registrar clientes y pedidos, validar nombres, borrador del pedido (productos y subtotal), progreso de preparación y mensajes |
| `ConsultaViewModel` | Productos y detalle | Menú de pizzas, stock de ingredientes y pizzas posibles |

## 3. Cómo se conectan las piezas

Los ViewModels reciben sus repositorios por el constructor. Como Android solo sabe crear ViewModels sin parámetros, se usan dos piezas en el módulo `app`:

- **`AppRepositorios`** (objeto único): crea los repositorios una sola vez. Así todos los ViewModels comparten los mismos datos.
- **`ViewModelFactory`**: arma cada ViewModel entregándole los repositorios que necesita.

`MainActivity` → `PizzeriaApp` pide los ViewModels a la factory → se los pasa a las pantallas.

> Los datos se guardan en memoria: al cerrar la app se pierden.

## 4. Funcionalidades

- Inicio con resumen del negocio.
- Registro de clientes con validación de nombre.
- Menú de pizzas con detalle, stock de ingredientes y pizzas posibles.
- Armado de pedidos con varios productos, subtotal, descuento de aniversario y preparación simulada con barra de progreso.
- Navegación con barra inferior, menú lateral y animaciones de transición.


## 5. Cómo ejecutar

1. Abrir la carpeta `PizzeriaApp` en Android Studio y esperar la sincronización de Gradle.
2. Elegir un emulador o dispositivo.
3. Ejecutar el módulo `app`.