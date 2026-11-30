# App de Empleados

App Android en Kotlin y Jetpack Compose para registrar, buscar, editar y eliminar empleados de una empresa pequeña. Los datos se guardan en memoria.

Video: https://youtu.be/EyHq0HZtzwc

![Lista, filtro y validaciones](capturas/tira_1.png)
![Detalle, edición, confirmación y tema oscuro](capturas/tira_2.png)

## Pantallas

- **Lista:** resumen del equipo, búsqueda por nombre y filtro por departamento.
- **Registro y edición:** nueve campos con validación, incluida la cédula ecuatoriana.
- **Detalle:** datos completos, editar y eliminar con confirmación.

## Cómo ejecutar

Abrir la carpeta en Android Studio y pulsar Run. Android 7.0 (API 24) o superior.

Pruebas unitarias:

```
./gradlew testDebugUnitTest
```

## Estructura

| Archivo | Contenido |
|---|---|
| `Empleado.kt` | Modelo y datos de ejemplo ficticios |
| `Validaciones.kt` | Reglas del formulario, búsqueda y promedio |
| `EmpleadosViewModel.kt` | Estado de la lista |
| `Navegacion.kt` | Rutas y NavHost |
| `Pantalla*.kt` | Lista, formulario y detalle |
| `Componentes.kt` | Componentes reutilizables |

## Integrantes

- Bryan Baquero, desarrollador
- Alejandro Arias, desarrollador

Desarrollo de Aplicaciones Móviles, Universidad Indoamérica, 2026.
