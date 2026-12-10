# Pizzería Di Lorenzo — Semana 8: Aplicando Android UI

App Android en Kotlin para gestionar una pizzería. Curso Desarrollo de Aplicaciones Móviles (PMY2201), Duoc UC.
Extiende la Semana 7 (MVVM, SOLID, KISS) con componentes de Android, interfaz en Compose con Material 3 e intents.

## Estructura

- `:app`: Activities, Service, Receiver, Provider y `AppRepositorios` (datos en memoria compartidos).
- `:data`: modelos y repositorios.
- `:ui`: pantallas Compose, componentes y ViewModels.
- `:utils`: formatos y utilidades.

## Componentes

- **Activities:** Inicio, Pedidos, Detalle de pedido, Clientes, Productos y Repartidores.
- **Service (`PedidoService`):** servicio en primer plano que notifica cuando un pedido sale a reparto o se entrega. Pide el permiso de notificaciones en ejecución.
- **BroadcastReceiver (`WifiReceiver`):** registrado en el Inicio con un `IntentFilter`; avisa cuando hay conexión Wi-Fi.
- **ContentProvider (`PedidoProvider`):** expone los pedidos en solo lectura, protegido con el permiso `LEER_PEDIDOS`. La app lo usa en el botón Exportar.

## Intents

- **Explícitos:** navegación entre Activities y envío del id del pedido con `putExtra`.
- **Implícito:** compartir con `ACTION_SEND`.
- **Intent filter:** el detalle se abre desde un enlace `pizzeria://pedido/{id}`.

## Interfaz

- Inicio con logo, resumen y botones a cada sección.
- Barra de navegación inferior para moverse entre pantallas.
- Formulario de pedido con validación en tiempo real.
- Lista de pedidos con botones Actualizar y Cancelar.

## Cómo probar

- **Service:** crear un pedido y pulsar Actualizar hasta Entregado.
- **Receiver:** `adb shell svc wifi disable` y luego `enable`, con la app en el Inicio.
- **Intent filter:** `adb shell am start -a android.intent.action.VIEW -d "pizzeria://pedido/<id>"`
- **Provider:** `adb shell content query --uri content://com.duoc.pizzeriaapp.provider/pedidos` es rechazado sin el permiso.

## Limitaciones

- Los datos se guardan solo en memoria.
- El Wi-Fi usa `CONNECTIVITY_ACTION` (obsoleto, solo advertencia).