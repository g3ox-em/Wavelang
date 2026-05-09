package com.example.wavelang

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etCodigo: EditText
    private lateinit var rgCategoria: RadioGroup
    private lateinit var etPrecioVenta: EditText
    private lateinit var etPrecioCosto: EditText
    private lateinit var etStockInicial: EditText
    private lateinit var etStockMinimo: EditText
    private lateinit var btnGuardar: Button

    private lateinit var tvLista: TextView
    private val listaProductos = mutableListOf<Producto>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        etNombre = findViewById(R.id.etNombre)
        etCodigo = findViewById(R.id.etCodigo)
        rgCategoria = findViewById(R.id.rgCategoria)
        etPrecioVenta = findViewById(R.id.etPrecioVenta)
        etPrecioCosto = findViewById(R.id.etPrecioCosto)
        etStockInicial = findViewById(R.id.etStockInicial)
        etStockMinimo = findViewById(R.id.etStockMinimo)
        btnGuardar = findViewById(R.id.btnGuardar)
        tvLista = findViewById(R.id.tvLista)

        btnGuardar.setOnClickListener {
            guardarProducto()
        }
    }

    private fun guardarProducto() {
        val nombre = etNombre.text.toString().trim()
        val codigo = etCodigo.text.toString().trim()
        val precioVenta = etPrecioVenta.text.toString().trim()
        val precioCosto = etPrecioCosto.text.toString().trim()
        val stockInicial = etStockInicial.text.toString().trim()
        val stockMinimo = etStockMinimo.text.toString().trim()

        val categoria = when (rgCategoria.checkedRadioButtonId) {
            R.id.rbAlimentos -> "Alimentos"
            R.id.rbLimpieza -> "Limpieza"
            R.id.rbOtro -> "Otro"
            else -> "Sin categoría"
        }

        if (nombre.isEmpty()) {
            etNombre.error = "El nombre es obligatorio"
            return
        }

        if (codigo.isEmpty()) {
            etCodigo.error = "El código es obligatorio"
            return
        }

        if (precioVenta.isEmpty()) {
            etPrecioVenta.error = "El precio de venta es obligatorio"
            return
        }

        if (precioCosto.isEmpty()) {
            etPrecioCosto.error = "El precio de costo es obligatorio"
            return
        }

        if (stockInicial.isEmpty()) {
            etStockInicial.error = "El stock inicial es obligatorio"
            return
        }

        if (stockMinimo.isEmpty()) {
            etStockMinimo.error = "El stock mínimo es obligatorio"
            return
        }

        val producto = Producto(
            nombre = nombre,
            codigo = codigo,
            categoria = categoria,
            precioVenta = precioVenta.toDouble(),
            precioCosto = precioCosto.toDouble(),
            stockInicial = stockInicial.toInt(),
            stockMinimo = stockMinimo.toInt()
        )

        listaProductos.add(producto)

        actualizarLista()

        limpiarCampos()

        Toast.makeText(this, "¡Producto guardado correctamente!", Toast.LENGTH_SHORT).show()
    }

    private fun actualizarLista() {
        if (listaProductos.isEmpty()) {
            tvLista.text = "No hay registros aún."
            return
        }

        val texto = StringBuilder()
        listaProductos.forEachIndexed { indice, producto ->
            texto.append("${indice + 1}. ${producto.nombre}\n")
            texto.append("${producto.codigo} ${producto.categoria}:\n")
            texto.append("Precio de venta: Q${producto.precioVenta}\n")
            texto.append("Precio de costo: Q${producto.precioCosto}\n")
            texto.append("Stock inicial: ${producto.stockInicial}\n")
            texto.append("Stock mínimo: ${producto.stockMinimo}\n\n")
        }

        tvLista.text = texto.toString()
    }

    private fun limpiarCampos() {
        etNombre.text.clear()
        etCodigo.text.clear()
        rgCategoria.clearCheck()
        etPrecioVenta.text.clear()
        etPrecioCosto.text.clear()
        etStockInicial.text.clear()
        etStockMinimo.text.clear()
        rgCategoria.check(R.id.rbAlimentos)
    }
}