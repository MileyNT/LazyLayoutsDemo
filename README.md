# A4 — LazyLayoutsDemo: Listas dinámicas

**Materia:** Programación para Dispositivos Móviles · CUVALLES, UdeG
**Profesor:** Jorge Ernesto Castillo Rizo

App del catálogo de la tiendita "La Esquina", hecha con Jetpack Compose
y Material 3. Demuestra las listas perezosas de Compose:

- **LazyRow horizontal** con los productos destacados (4 de inicio).
- **LazyColumn vertical** con el catálogo completo (10 productos de inicio:
  pan dulce, tortillas, leche, huevos, café, azúcar, aceite, arroz,
  frijol y refresco), cada uno en una Card con nombre, precio y descripción.
- **Lista dinámica:** el botón flotante (+) abre un diálogo para agregar
  un producto nuevo (nombre, precio, descripción y si es destacado); la
  lista se actualiza sola al agregarlo. Cada tarjeta tiene un botón de
  papelera para eliminar el producto.

## Estructura del código

- `app/src/main/java/com/example/lazylayoutsdemo/MainActivity.kt` —
  actividad principal (Scaffold y tema).
- `app/src/main/java/com/example/lazylayoutsdemo/modelo/Producto.kt` —
  modelo `Producto` y el catálogo inicial de 10 productos.
- `app/src/main/java/com/example/lazylayoutsdemo/ui/CatalogoScreen.kt` —
  pantalla del catálogo, tarjetas y diálogo para agregar productos.
- `app/src/main/java/com/example/lazylayoutsdemo/ui/theme/` — tema
  Material 3 (colores, tipografía).

## Cómo abrirlo y correrlo

1. En Android Studio: **File → Open** y elige esta carpeta.
2. Espera a que termine el **Sync de Gradle**.
3. Corre la app con **Run** (emulador o dispositivo físico).

Versiones usadas: AGP 8.2.2, Kotlin 1.9.24, Compose BOM 2024.09.00,
compileSdk 34, minSdk 24, Java 17.
