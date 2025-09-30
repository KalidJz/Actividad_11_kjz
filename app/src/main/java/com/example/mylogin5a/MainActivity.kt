package com.example.mylogin5a

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mylogin5a.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Creamos la conexión a la BD
        val dbHelper = DBHelperUsuario(this)

        // ✅ Ir a pantalla de registro al hacer clic en "Registrarse"
        binding.tvRegistrarse.setOnClickListener {
            val intent = Intent(this, MainActivityRegistrar::class.java)
            startActivity(intent)
        }

        // 🔐 Botón Login
        binding.btnLogin.setOnClickListener {
            val loginInput = binding.txtUsuario.text.toString().trim()
            val passInput = binding.txtPassword.text.toString().trim()

            if (loginInput.isEmpty() || passInput.isEmpty()) {
                Toast.makeText(this, "Por favor llena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val db = dbHelper.readableDatabase
            val selectionArgs = arrayOf(loginInput, passInput)

            val cursor = db.rawQuery(
                "SELECT * FROM usuarios WHERE userLogin = ? AND userPass = ?",
                selectionArgs
            )

            if (cursor.moveToFirst()) {
                Toast.makeText(this, "✅ Usuario correcto :-)", Toast.LENGTH_SHORT).show()

                // Aquí puedes redirigir a otra Activity (por ejemplo, menú principal)
                // val intent = Intent(this, MenuPrincipal::class.java)
                // startActivity(intent)
            } else {
                Toast.makeText(this, "❌ Usuario inválido :-(", Toast.LENGTH_SHORT).show()
            }

            cursor.close()
            db.close()
        }
    }
}
