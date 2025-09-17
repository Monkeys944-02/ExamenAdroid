package com.example.practicaacademica1_kotlinlistadodealumnos

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.practicaacademica1_kotlinlistadodealumnos.databinding.ActivityMainBinding
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    data class Agenda(
        val nombre: String,
        val nocontrol: String
    )
    private lateinit var binding: ActivityMainBinding
    private val listaAgenda = ArrayList<Agenda>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        binding.lblTitulo.text="Agenda"

        binding.btnAgregar.setOnClickListener {
            val nombre = binding.txtName.text.toString().trim()
            val nocontrol = binding.txtNoCuenta.text.toString().trim()

            if (nombre.isEmpty() || nocontrol.isEmpty()) {
                Toast.makeText(this, "No dejes campos vacíos", Toast.LENGTH_SHORT).show()
            } else {
                val contacto = Agenda(nombre, nocontrol)
                listaAgenda.add(contacto)

                binding.txtContador.text = "Contactos: ${listaAgenda.size}"

                binding.txtName.text.clear()
                binding.txtNoCuenta.text.clear()
            }
        }

        binding.btnVerAgenda.setOnClickListener {
            val buscarNoControl = binding.txtBuscarNoCuenta.text.toString().trim() // PlainText para buscar

            if (buscarNoControl.isEmpty()) {
                Toast.makeText(this, "Ingresa un número de control para buscar", Toast.LENGTH_SHORT).show()
            } else {
                val contacto = listaAgenda.find { it.nocontrol == buscarNoControl }

                if (contacto != null) {
                    val intent = Intent(this, MainActivity2::class.java)
                    intent.putExtra("nombre", contacto.nombre)
                    intent.putExtra("nocontrol", contacto.nocontrol)
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "No se encontró un contacto con ese número de control", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}