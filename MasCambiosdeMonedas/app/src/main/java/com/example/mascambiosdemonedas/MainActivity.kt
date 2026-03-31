package com.example.mascambiosdemonedas

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTextCantidad: EditText
    private lateinit var spinnerOrigen: Spinner
    private lateinit var spinnerDestino: Spinner
    private lateinit var textResultado: TextView

    // Tasas respecto al USD (moneda base)
    private val tasas = mapOf(
        "USD (Dólar estadounidense)" to 1.0,
        "PEN (Sol peruano)" to 3.65,
        "EUR (Euro)" to 0.92,
        "GBP (Libra esterlina)" to 0.78,
        "INR (Rupia india)" to 83.0,
        "BRL (Real brasileño)" to 5.0,
        "MXN (Peso mexicano)" to 17.0,
        "CNY (Yuan chino)" to 7.2,
        "JPY (Yen japonés)" to 150.0
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextCantidad = findViewById(R.id.editTextCantidad)
        spinnerOrigen = findViewById(R.id.spinnerOrigen)
        spinnerDestino = findViewById(R.id.spinnerDestino)
        textResultado = findViewById(R.id.textResultado)

        val monedas = tasas.keys.toList()

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            monedas
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        spinnerOrigen.adapter = adapter
        spinnerDestino.adapter = adapter
    }

    fun convertir(view: View) {

        val cantidadTexto = editTextCantidad.text.toString().trim()

        if (cantidadTexto.isEmpty()) {
            mostrarError("ingresa una cantidad")
            return
        }

        val cantidad = cantidadTexto.toDoubleOrNull()
        if (cantidad == null || cantidad <= 0) {
            mostrarError("Numero invalido")
            return
        }

        val origen = spinnerOrigen.selectedItem.toString()
        val destino = spinnerDestino.selectedItem.toString()

        // Evitar conversión innecesaria
        if (origen == destino) {
            textResultado.text = "Misma moneda, no hay conversión"
            return
        }

        val tasaOrigen = tasas[origen]
        val tasaDestino = tasas[destino]

        if (tasaOrigen == null || tasaDestino == null) {
            mostrarError("Moneda no valida")
            return
        }

        // Paso 1: convertir a USD
        val enUSD = cantidad / tasaOrigen

        // Paso 2: convertir a destino
        val resultado = enUSD * tasaDestino

        textResultado.text =
            "Resultado:\n${"%.2f".format(cantidad)} $origen = ${"%.2f".format(resultado)} $destino"
    }

    private fun mostrarError(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
    }
}