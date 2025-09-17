package com.example.practicaacademica1_kotlinlistadodealumnos

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.practicaacademica1_kotlinlistadodealumnos.databinding.ActivityMain2Binding
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicaacademica1_kotlinlistadodealumnos.databinding.ActivityMainBinding

class MainActivity2 : AppCompatActivity() {
    private lateinit var binding2: ActivityMain2Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding2 = ActivityMain2Binding.inflate(layoutInflater)
        setContentView(binding2.root)

        binding2.lblTitulo2.text = "Agenda detalles contacto"

        val nombreRecibido = intent.getStringExtra("nombre")
        val nocontrolRecibido = intent.getStringExtra("nocontrol")

        binding2.txtVerNombre.text = "Nombre: $nombreRecibido"
        binding2.txtVerNoControl.text = "No. Control: $nocontrolRecibido"

        binding2.btnRegresar.setOnClickListener {
            finish()
        }
    }
}