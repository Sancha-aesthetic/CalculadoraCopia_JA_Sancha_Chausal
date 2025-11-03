package com.example.calculadoracopia_ja_sancha_chausal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class SegundaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_segundo)

        val botonVolver = findViewById<Button>(R.id.btnNavegacion2)
        botonVolver.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        val usuario = intent.getStringExtra(MainActivity.EXTRA_ID)
        val edad = intent.getIntExtra(MainActivity.EXTRA_EDAD, 0)
        val localidad = intent.getStringExtra(MainActivity.EXTRA_LOC)

        val msg = "Usuario: $usuario\nEdad: $edad\nLocalidad: $localidad"

        Toast.makeText(this, msg, Toast.LENGTH_LONG).show()

        val tvMensaje = findViewById<TextView>(R.id.tvMensaje)
        tvMensaje.text = msg
    }
}
