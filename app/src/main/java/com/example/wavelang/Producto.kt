package com.example.wavelang

data class Producto(
    val nombre: String,
    val codigo: String,
    val categoria: String,
    val precioVenta: Double,
    val precioCosto: Double,
    val stockInicial: Int,
    val stockMinimo: Int
)