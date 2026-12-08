package com.example.lazylayoutsdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.lazylayoutsdemo.ui.PantallaCatalogo
import com.example.lazylayoutsdemo.ui.theme.LazyLayoutsDemoTheme

/**
 * A4 - Listas dinámicas (LazyRow y LazyColumn)
 * Programación para Dispositivos Móviles
 * Universidad de Guadalajara - CUVALLES
 *
 * La app es el catálogo de la tiendita "La Esquina": una LazyRow
 * horizontal con los productos destacados y una LazyColumn vertical
 * con el catálogo completo. El usuario puede agregar productos nuevos
 * con el botón flotante (+) y eliminarlos con el botón de la papelera;
 * la lista se actualiza sola porque vive en un estado observable.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LazyLayoutsDemoTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PantallaCatalogo()
                }
            }
        }
    }
}
