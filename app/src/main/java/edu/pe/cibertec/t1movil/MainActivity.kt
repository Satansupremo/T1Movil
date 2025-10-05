package edu.pe.cibertec.t1movil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import edu.pe.cibertec.t1movil.models.*
import edu.pe.cibertec.t1movil.ui.theme.T1MovilTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            T1MovilTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CarritoScreen()
                }
            }
        }
    }
}

@Composable
fun CarritoScreen() {
    val carrito = remember { Carrito() }

    var titulo by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var cantidad by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf(Categoria.SIN_CATEGORIA) }

    // Estados para cálculo
    var subtotal by remember { mutableStateOf(0.0) }
    var descuento by remember { mutableStateOf(0) }
    var total by remember { mutableStateOf(0.0) }
    var mensaje by remember { mutableStateOf("") }
    var color by remember { mutableStateOf(Color.Gray) }

    Column(modifier = Modifier.padding(16.dp)) {

        // AGREGAR LIBRO
        Text("Agregar Libro", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = precio,
            onValueChange = { precio = it },
            label = { Text("Precio") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = cantidad,
            onValueChange = { cantidad = it },
            label = { Text("Cantidad") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        // Selector de categoría
        var expanded by remember { mutableStateOf(false) }
        Box(modifier = Modifier.fillMaxWidth()) {
            Button(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) {
                Text(text = "Categoría: ${categoria.name}")
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                Categoria.values().forEach { cat ->
                    DropdownMenuItem(
                        text = { Text(cat.name) },
                        onClick = {
                            categoria = cat
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (titulo.isNotBlank() && precio.toDoubleOrNull() != null && cantidad.toIntOrNull() != null) {
                    carrito.agregarLibro(
                        Libro(
                            titulo,
                            precio.toDouble(),
                            cantidad.toInt(),
                            categoria
                        )
                    )
                    titulo = ""
                    precio = ""
                    cantidad = ""
                    categoria = Categoria.SIN_CATEGORIA
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agregar Libro")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // LISTA DE LIBROS
        Text("Carrito", style = MaterialTheme.typography.titleMedium)
        LazyColumn(modifier = Modifier.fillMaxWidth().heightIn(max = 200.dp)) {
            items(carrito.libros) { libro ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("${libro.titulo} - ${libro.categoria.name} - S/.${libro.precio} x${libro.cantidad}")
                    Button(onClick = { carrito.eliminarLibro(libro) }) {
                        Text("Eliminar")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // BOTÓN CALCULAR
        Button(
            onClick = {
                descuento = carrito.obtenerDescuento()
                subtotal = carrito.obtenerSubtotal()
                total = carrito.obtenerTotal()
                mensaje = carrito.obtenerMensaje()
                color = carrito.obtenerColor()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular Total")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // RESUMEN
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(color)
                .padding(16.dp)
        ) {
            Column {
                Text("Subtotal: S/.${subtotal}")
                Text("Descuento: ${descuento}%")
                Text("Total: S/.${total}")
                Text(mensaje)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // BOTÓN LIMPIAR
        Button(
            onClick = {
                carrito.limpiar()
                subtotal = 0.0
                descuento = 0
                total = 0.0
                mensaje = ""
                color = Color.Gray
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Limpiar Carrito")
        }
    }
}
