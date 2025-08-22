package com.example.guia6

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class activity_registro : AppCompatActivity() {
    private lateinit var etNombre: TextInputEditText
    private lateinit var etApellido: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var rgGenero: RadioGroup
    private lateinit var rbMasculino: RadioButton
    private lateinit var rbFemenino: RadioButton
    private lateinit var cbTerminos: CheckBox
    private lateinit var btnRegistrar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        inicializarVistas()

        configurarListeners()
    }

    private fun inicializarVistas() {
        etNombre = findViewById(R.id.etNombre)
        etApellido = findViewById(R.id.etApellido)
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        rgGenero = findViewById(R.id.rgGenero)
        rbMasculino = findViewById(R.id.rbMasculino)
        rbFemenino = findViewById(R.id.rbFemenino)
        cbTerminos = findViewById(R.id.cbTerminos)
        btnRegistrar = findViewById(R.id.btnRegistrar)
    }

    private fun configurarListeners() {
        btnRegistrar.setOnClickListener {
            if (validarFormulario()) {
                registrarUsuario()
            }
        }

        rgGenero.setOnCheckedChangeListener { _, checkedId ->
            val generoSeleccionado = when (checkedId) {
                R.id.rbMasculino -> "Masculino"
                R.id.rbFemenino -> "Femenino"
                else -> "No seleccionado"
            }
        }

        cbTerminos.setOnCheckedChangeListener { _, isChecked ->
            btnRegistrar.isEnabled = isChecked
            btnRegistrar.alpha = if (isChecked) 1.0f else 0.5f
        }

        btnRegistrar.isEnabled = false
        btnRegistrar.alpha = 0.5f
    }

    private fun validarFormulario(): Boolean {
        var esValido = true

        if (etNombre.text.toString().trim().isEmpty()) {
            etNombre.error = "El nombre es obligatorio"
            esValido = false
        }

        if (etApellido.text.toString().trim().isEmpty()) {
            etApellido.error = "El apellido es obligatorio"
            esValido = false
        }

        val email = etEmail.text.toString().trim()
        if (email.isEmpty()) {
            etEmail.error = "El email es obligatorio"
            esValido = false
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Ingrese un email válido"
            esValido = false
        }

        val password = etPassword.text.toString().trim()
        if (password.isEmpty()) {
            etPassword.error = "La contraseña es obligatoria"
            esValido = false
        } else if (password.length < 6) {
            etPassword.error = "La contraseña debe tener al menos 6 caracteres"
            esValido = false
        }

        if (rgGenero.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Por favor seleccione un género", Toast.LENGTH_SHORT).show()
            esValido = false
        }

        if (!cbTerminos.isChecked) {
            Toast.makeText(this, "Debe aceptar los términos y condiciones", Toast.LENGTH_SHORT).show()
            esValido = false
        }

        return esValido
    }

    private fun registrarUsuario() {
        val nombre = etNombre.text.toString().trim()
        val apellido = etApellido.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()

        val genero = when (rgGenero.checkedRadioButtonId) {
            R.id.rbMasculino -> "Masculino"
            R.id.rbFemenino -> "Femenino"
            else -> ""
        }

        val usuario = Usuario(nombre, apellido, email, password, genero)

        mostrarResumenRegistro(usuario)
    }

    private fun mostrarResumenRegistro(usuario: Usuario) {
        val mensaje = """
            ¡Registro exitoso!
            
            Nombre: ${usuario.nombre} ${usuario.apellido}
            Email: ${usuario.email}
            Género: ${usuario.genero}
        """.trimIndent()

        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()

        limpiarFormulario()
    }

    private fun limpiarFormulario() {
        etNombre.text?.clear()
        etApellido.text?.clear()
        etEmail.text?.clear()
        etPassword.text?.clear()
        rgGenero.clearCheck()
        cbTerminos.isChecked = false
    }

    data class Usuario(
        val nombre: String,
        val apellido: String,
        val email: String,
        val password: String,
        val genero: String
    )
}