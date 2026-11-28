# PizzeriaApp - Semana 6

Aplicación móvil para Android, escrita en Kotlin con Jetpack Compose. Actividad "Animaciones, menús y notificaciones de progreso" (Desarrollo de Aplicaciones Móviles, Semana 6).

Es la misma app de la Semana 5 (arquitectura modular con `ViewModel` y `LiveData`), ahora con pantalla de arranque (splash), navegación entre pantallas con tres menús, animaciones Fade In/Out, pedidos con varios productos y notificaciones de progreso.

## Qué hace

- **Splash** con el logo de Pizzería Di Lorenzo: Fade In, indicador de carga con el mensaje "Cargando datos..." y Fade Out.
- **Inicio (Home)** en formato dashboard: clientes, pedidos, último cliente y total vendido.
- **Clientes:** registro de clientes con validación del nombre y lista en tarjetas.
- **Productos:** lista de pizzas y, al tocar una, su detalle con ingredientes, inventario y pizzas que se pueden preparar.
- **Pedidos:** se elige el cliente, se agregan uno o varios productos y se registra el pedido. Cada pedido abre un detalle con sus productos, subtotal, descuento y total.
- **Notificaciones:** aviso con el descuento aplicado al registrar un pedido, y aviso de "pedido listo" al terminar su preparación.

## Requisitos de la actividad

| Requisito | Dónde está |
|---|---|
| Fade In al iniciar | `SplashScreen`, con `AnimatedVisibility` y `fadeIn` |
| Fade Out al cambiar de pantalla | `Transicion`, que envuelve cada pantalla con `AnimatedVisibility`, `fadeOut` y `fadeIn` con retraso para que no se encimen |
| Menú desplegable con íconos | `BarraSuperior`, con `DropdownMenu` y un ícono por opción |
| Menú lateral (drawer) | `MenuLateral`, con `ModalNavigationDrawer`, que se abre desde la hamburguesa de la barra superior |
| Menú de navegación inferior | `BarraInferior`, con `NavigationBar` |
| Indicador de progreso | `CircularProgressIndicator` en el splash y `LinearProgressIndicator` en Pedidos |
| Progreso integrado con estado | `ResumenViewModel` expone `preparando` y `progreso` como `LiveData`, y la pantalla los observa |
| Mensajes personalizados | "Cargando datos...", "Preparando pedido...", "Pedido listo para ..." |
| Integración con la lógica existente | Las pantallas leen del `Repositorio` del módulo `:data` a través del `ViewModel`, y usan las validaciones y formatos de `:utils` |

## Estructura modular

```
PizzeriaApp/
├── app/      # MainActivity, PizzeriaApp (raíz de la interfaz) y tema
├── data/     # Clases del negocio (model) y Repositorio
├── ui/       # Pantallas, componentes y ResumenViewModel
└── utils/    # Validaciones y formato de precios
```

| Módulo | Contenido principal |
|---|---|
| `:data` | `Cliente`, `Pedido`, `Producto`, `Pizza` y apoyos (`model`), `Repositorio`, `ProductoItem` |
| `:utils` | `esCorreoValido`, `formatearTelefono`, `cantidadValida`, `esNombreValido`, `formatearPrecio` |
| `:ui` | Pantallas: `SplashScreen`, `HomeScreen`, `ClientesScreen`, `ProductosScreen`, `ProductoDetalleScreen`, `PedidosScreen`, `PedidoDetalleScreen`. Componentes: `BarraSuperior`, `BarraInferior`, `MenuLateral`, `Selector`, `Transicion`, `Notificaciones`. Además `Pantallas` (enum de destinos) y `ResumenViewModel` |
| `:app` | `MainActivity` (punto de entrada) y `PizzeriaApp` (navegación y estructura general) |

## Cómo navega la app

`MainActivity` solo arranca la interfaz y llama a `PizzeriaApp`. Esta guarda en estados cuál es la pantalla actual (`pantallaActual`) y si hay un detalle abierto (`pedidoSeleccionado`, `productoSeleccionado`).

Los tres menús (barra inferior, desplegable de la barra superior y menú lateral) leen del mismo enum `Pantallas`, y comparten una sola función de navegación. Si se agrega una pantalla nueva al enum, aparece en los tres.

Cada pantalla se dibuja dentro de `Transicion`, que la muestra u oculta con `AnimatedVisibility`. El botón Atrás del teléfono cierra los detalles.

## Pedidos con varios productos

1. Elegir el cliente.
2. Elegir un producto y tocar **Agregar**, tantas veces como se necesite. Los productos se muestran en una tarjeta con su subtotal.
3. Tocar **Registrar pedido**, que crea el pedido con todos los productos agregados.

Al registrarlo se avisa el descuento de aniversario (si corresponde) y comienza la preparación, con una barra de progreso de 5 segundos. Al terminar, el pedido pasa a `LISTO` y llega la notificación.

## Documentación del código

Las clases y funciones públicas tienen comentarios KDoc (`/** ... */`) que explican qué hacen, cómo se usan y qué recibe cada parámetro (`@param`).

## Pruebas

Se ejecutó la misma lista de pruebas en dos emuladores de distinto tamaño (Pixel 4 y Medium Phone). El detalle completo, con observaciones y ajustes, está en [`PRUEBAS.md`](PRUEBAS.md).

| # | Prueba | Pixel 4 | Medium Phone |
|---|---|---|---|
| 1 | Abrir la app: splash con Fade In, indicador de carga, Fade Out y entrada al Inicio | ✅ | ✅ |
| 2 | Menú inferior: cambia entre las cuatro pantallas con Fade | ✅ | ✅ |
| 3 | Menú superior (tres puntos): se despliega con íconos y navega | ✅ | ✅ |
| 4 | Registrar un cliente: aparece en la lista y sube el contador del Inicio | ✅ | ✅ |
| 5 | Detalle de un producto: ingredientes, inventario y pizzas posibles | ✅ | ✅ |
| 6 | Registrar un pedido: barra de progreso, aviso del descuento, estado `LISTO` y aviso "Pedido listo" | ✅ | ✅ |
| 7 | Detalle de un pedido: subtotal, descuento y total | ✅ | ✅ |
| 8 | Botón Atrás en un detalle: vuelve a la lista | ✅ | ✅ |
| 9 | Desplazamiento (scroll) en todas las pantallas con varios elementos | ✅ | ✅ |
| 10 | Menú lateral (drawer): se abre con la hamburguesa y navega | ⏳ | ⏳ |
| 11 | Pedido con varios productos: Agregar y Registrar pedido | ⏳ | ⏳ |
| 12 | Validación del nombre del cliente: rechaza números y símbolos | ⏳ | ⏳ |

Ajustes hechos a partir de las pruebas:

- Las pantallas de Clientes y Pedidos pasaron a una sola lista deslizable, porque la parte superior ocupaba casi todo el alto y la lista no se podía recorrer.
- El pedido de ejemplo del repositorio ahora parte en estado `LISTO`.
- Al terminar la preparación, el pedido se reemplaza por una copia con el estado nuevo, para que la pantalla se redibuje sin cambiar de pestaña.

## Limitaciones

- El tiempo de preparación (5 segundos) es una **simulación**, porque los datos viven en memoria y responden al instante.
- Los datos no se guardan: al cerrar la app vuelven a los de ejemplo.
- El inventario es de ejemplo y no baja al registrar pedidos.
- El detalle de un pedido muestra el estado que tenía al abrirlo; para ver el estado actualizado hay que volver a abrirlo.
- El descuento de aniversario (15 %) viene de la lógica de la Semana 3 y aplica durante noviembre.

## Cómo ejecutarlo

1. Abrir el proyecto en Android Studio y esperar el Gradle sync.
2. Elegir un emulador (Pixel 4 o Medium Phone) o un dispositivo físico.
3. Ejecutar el módulo `app` con el botón verde.

## Capturas

Las capturas de la entrega están en la carpeta `capturas/`:

- Efecto de las animaciones (Fade In/Out).
- Menús interactivos funcionando.
- Notificaciones de progreso en acción.