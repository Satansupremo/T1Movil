package edu.pe.cibertec.t1movil.models

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.graphics.Color

class Carrito {

    private var mensaje: String = ""
    private var color: Color = Color.Gray
    val libros = mutableStateListOf<Libro>() // Lista observable para Compose

    fun agregarLibro(libro: Libro) {
        libros.add(libro)
    }

    fun eliminarLibro(libro: Libro) {
        libros.remove(libro)
    }

    fun limpiar() {
        libros.clear()
        mensaje = ""
        color = Color.Gray
    }

    fun obtenerSubtotal(): Double = libros.sumOf { it.precio * it.cantidad }

    fun obtenerDescuento(): Int {
        val cantidad = libros.size
        val descuento = when {
            cantidad in 3..5 -> 10
            cantidad in 6..10 -> 15
            cantidad >= 11 -> 20
            else -> 0
        }

        mensaje = when(descuento) {
            10 -> "!Genial! Ahorraste: S/.$descuento"
            15 -> "!Excelente! Ahorraste: S/.$descuento"
            20 -> "!Increíble! Ahorraste: S/.$descuento"
            else -> "!No hay descuento aplicado!"
        }

        color = when(descuento) {
            10 -> Color.Green
            15 -> Color.Blue
            20 -> Color(0xFFFFD700) // dorado
            else -> Color.Gray
        }

        return descuento
    }

    fun obtenerColor(): Color = color
    fun obtenerMensaje(): String = mensaje
    fun obtenerTotal(): Double = obtenerSubtotal() * (1 - obtenerDescuento() / 100.0)
    fun obtenerCantidadLibros(): Int = libros.size
}
