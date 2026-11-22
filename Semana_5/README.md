# PizzeriaApp

Aplicación móvil para Android, escrita en Kotlin con Jetpack Compose. Actividad "Integrando Kotlin en Android Studio" (Desarrollo de Aplicaciones Móviles, Semana 5).

## Qué hace

Muestra una pantalla de resumen con:

- El número total de clientes registrados.
- El número total de pedidos realizados.
- El nombre del último cliente registrado.

Los datos se actualizan dinámicamente: dos botones registran un cliente o un pedido de ejemplo, y el resumen cambia sin recargar la pantalla.

## Estructura modular

```
PizzeriaApp/
├── app/      # MainActivity: punto de entrada, conecta ViewModel y pantalla
├── data/     # Clases del negocio y Repositorio
├── ui/       # ResumenViewModel y PantallaResumen (Compose)
└── utils/    # Funciones reutilizables (validaciones)
```

| Módulo | Contenido | Depende de |
|---|---|---|
| `:data` | `Cliente`, `Producto`, `Pedido` y clases de apoyo (`model`), más `Repositorio` | — |
| `:utils` | `esCorreoValido`, `formatearTelefono`, `cantidadValida` | — |
| `:ui` | `ResumenViewModel` y `PantallaResumen` | `:data`, `:utils` |
| `:app` | `MainActivity` | `:ui`, `:data`, `:utils` |

## Flujo de los datos

```
Repositorio  →  ResumenViewModel  →  PantallaResumen
(listas en       (LiveData con        (Compose, observeAsState,
 memoria)         los totales)         se redibuja sola)
```

- **Repositorio:** guarda en memoria las listas de clientes y pedidos, con datos de ejemplo.
- **ResumenViewModel:** lee los datos del repositorio y los expone como `LiveData`.
- **PantallaResumen:** dibuja el resumen y avisa al ViewModel cuando se toca un botón.

## Gradle

- Dependencias entre módulos con `implementation(project(":modulo"))`, declaradas en `settings.gradle.kts` y en el `build.gradle.kts` de cada módulo.
- Jetpack Compose (con BOM), ViewModel y LiveData, y Kotlin Coroutines en `:ui`.
- `minSdk = 26` en todos los módulos, porque `Pedido` usa `LocalDate`.

## Cómo ejecutarlo

1. Abrir el proyecto en Android Studio y esperar el Gradle sync.
2. Elegir un emulador (por ejemplo Pixel 4) o un dispositivo físico.
3. Ejecutar el módulo `app` con el botón verde.
4. Tocar **Registrar cliente** o **Registrar pedido** para ver cómo se actualiza el resumen.

## Pantalla de ejemplo

```
Bienvenidos a la mejor pizzería de la ciudad

Clientes registrados: 2
Pedidos realizados: 1
Último cliente: Ana
```