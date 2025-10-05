package edu.pe.cibertec.t1movil.models

class Libro(
    val titulo: String,
    val precio: Double,
    val cantidad: Int,
    val categoria: Categoria = Categoria.SIN_CATEGORIA
) {
    fun obtenerSubTotal(): Double {
        return precio * cantidad
    }
}


