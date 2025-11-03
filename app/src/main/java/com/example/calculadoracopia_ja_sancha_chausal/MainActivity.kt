package com.example.calculadoracopia_ja_sancha_chausal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_ID = "id"
        const val EXTRA_EDAD = "edad"
        const val EXTRA_LOC = "localidad"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val etUsuario = findViewById<EditText>(R.id.etUsuario)
        val etEdad = findViewById<EditText>(R.id.etEdad)
        val etLocalidad = findViewById<EditText>(R.id.etLocalidad)
        val boton = findViewById<Button>(R.id.btnNavegacion)

        boton.setOnClickListener {
            val usuario = etUsuario.text.toString()
            val edad = etEdad.text.toString().toIntOrNull() ?: 0
            val localidad = etLocalidad.text.toString()

            val intent = Intent(this, SegundaActivity::class.java)
            intent.putExtra(EXTRA_ID, usuario)
            intent.putExtra(EXTRA_EDAD, edad)
            intent.putExtra(EXTRA_LOC, localidad)

            startActivity(intent)
        }
    }
}
