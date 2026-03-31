package com.example.pizzasapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var gridView: GridView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        gridView = findViewById(R.id.gridView)

        val nombres = listOf(
            "Pizza Pepperoni",
            "Pizza Hawaiana",
            "Pizza Cuatro Quesos",
            "Pizza Vegetariana",
            "Pizza BBQ",
            "Pizza Napolitana"
        )

        val imagenes = listOf(
            R.drawable.pepperoni,
            R.drawable.hawaiana,
            R.drawable.cuatro_quesos,
            R.drawable.vegetariana,
            R.drawable.bbq,
            R.drawable.napolitana
        )

        val adapter = PizzaAdapter(this, nombres, imagenes)
        gridView.adapter = adapter

        gridView.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(
                this,
                "Seleccionaste: ${nombres[position]}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}