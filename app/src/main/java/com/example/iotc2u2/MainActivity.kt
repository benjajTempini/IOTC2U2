package com.example.iotc2u2

import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.
import kotlin.math.log

class MainActivity : AppCompatActivity() {

    private lateinit var btnEnviar: Button
    private lateinit var btnPermiso: Button
    private lateinit var etTexto: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        btnEnviar = findViewById(R.id.btnEnviar)
        btnPermiso = findViewById(R.id.btnPermiso)
        etTexto = findViewById(R.id.etTexto)

        btnEnviar.setOnClickListener {
            val textoEnviado = etTexto.text.toString()
            if (textoEnviado.isNotEmpty()) {
                val intent = Intent(packagecon)
            }
        }


    }
}