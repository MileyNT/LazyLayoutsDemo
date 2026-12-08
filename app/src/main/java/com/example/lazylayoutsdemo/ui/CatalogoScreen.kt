package com.example.lazylayoutsdemo.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.lazylayoutsdemo.modelo.Producto
import com.example.lazylayoutsdemo.modelo.precioFormateado
import com.example.lazylayoutsdemo.modelo.productosIniciales

/**
 * Pantalla principal de la tiendita "La Esquina".
 *
 * Muestra:
 *  1. Una LazyRow horizontal con los productos destacados.
 *  2. Una LazyColumn vertical con el catálogo completo.
 *  3. Un botón flotante para agregar un producto nuevo de forma
 *     dinámica (diálogo con nombre, precio y descripción); cada
 *     tarjeta del catálogo tiene un botón para eliminarla.
 *
 * La lista vive en un [mutableStateListOf]: al agregar o quitar un
 * producto, Compose recompone la lista y la pantalla se actualiza sola.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaCatalogo() {
    // Estado de la lista: empieza con el catálogo inicial y cambia
    // cuando el usuario agrega o elimina productos.
    val productos = remember { mutableStateListOf(*productosIniciales.toTypedArray()) }
    var mostrarDialogo by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tiendita La Esquina") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { mostrarDialogo = true }) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Agregar producto"
                )
            }
        }
    ) { paddingInterno ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Encabezado
            item {
                Text(
                    text = "Catálogo de productos",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Todo para tu despensa, al mejor precio.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // 1. Productos destacados (LazyRow horizontal)
            item {
                Text(
                    text = "Destacados",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = productos.filter { it.destacado },
                        key = { it.id }
                    ) { producto ->
                        TarjetaDestacado(producto)
                    }
                }
            }

            // 2. Catálogo completo (LazyColumn vertical)
            item {
                Text(
                    text = "Catálogo completo (${productos.size} productos)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            items(
                items = productos,
                key = { it.id }
            ) { producto ->
                TarjetaProducto(
                    producto = producto,
                    onEliminar = { productos.remove(producto) }
                )
            }

            // Mensaje cuando el catálogo queda vacío
            if (productos.isEmpty()) {
                item {
                    Text(
                        text = "No hay productos. ¡Agrega el primero con el botón +!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }

    // Diálogo para agregar un producto nuevo
    if (mostrarDialogo) {
        DialogoAgregarProducto(
            onCancelar = { mostrarDialogo = false },
            onAgregar = { nombre, precio, descripcion, destacado ->
                val nuevoId = (productos.maxOfOrNull { it.id } ?: 0) + 1
                productos.add(
                    Producto(
                        id = nuevoId,
                        nombre = nombre,
                        precio = precio,
                        descripcion = descripcion,
                        destacado = destacado
                    )
                )
                mostrarDialogo = false
            }
        )
    }
}

/** Tarjeta compacta para la fila horizontal de destacados. */
@Composable
fun TarjetaDestacado(producto: Producto) {
    Card(
        modifier = Modifier.width(180.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Producto destacado",
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = producto.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = producto.descripcion,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = producto.precioFormateado(),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

/** Tarjeta de un producto del catálogo, con botón para eliminarlo. */
@Composable
fun TarjetaProducto(
    producto: Producto,
    onEliminar: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = producto.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = producto.descripcion,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = producto.precioFormateado(),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            IconButton(onClick = onEliminar) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Eliminar ${producto.nombre}"
                )
            }
        }
    }
}

/**
 * Diálogo con los campos para agregar un producto nuevo.
 * El botón "Agregar" solo se habilita cuando el nombre no está vacío
 * y el precio es un número mayor que cero.
 */
@Composable
fun DialogoAgregarProducto(
    onCancelar: () -> Unit,
    onAgregar: (nombre: String, precio: Double, descripcion: String, destacado: Boolean) -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var precioTexto by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var destacado by remember { mutableStateOf(false) }

    val precio = precioTexto.toDoubleOrNull()
    val datosValidos = nombre.isNotBlank() && precio != null && precio > 0.0

    AlertDialog(
        onDismissRequest = onCancelar,
        title = { Text("Agregar producto") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre") },
                    placeholder = { Text("Ej. Pan dulce") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = precioTexto,
                    onValueChange = { precioTexto = it },
                    label = { Text("Precio (MXN)") },
                    placeholder = { Text("Ej. 25.50") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = descripcion,
                    onValueChange = { descripcion = it },
                    label = { Text("Descripción") },
                    placeholder = { Text("Ej. Recién horneado") },
                    modifier = Modifier.fillMaxWidth()
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = destacado,
                        onCheckedChange = { destacado = it }
                    )
                    Text("Producto destacado")
                }
            }
        },
        confirmButton = {
            Button(
                enabled = datosValidos,
                onClick = {
                    onAgregar(
                        nombre.trim(),
                        precio ?: 0.0,
                        descripcion.trim().ifBlank { "Sin descripción." },
                        destacado
                    )
                }
            ) {
                Text("Agregar")
            }
        },
        dismissButton = {
            TextButton(onClick = onCancelar) {
                Text("Cancelar")
            }
        }
    )
}
