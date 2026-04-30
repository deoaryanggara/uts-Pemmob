package com.example.uts

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val username = findViewById<EditText>(R.id.etUsername)
        val password = findViewById<EditText>(R.id.etPassword)
        val login = findViewById<Button>(R.id.btnLogin)
        val register = findViewById<TextView>(R.id.tvRegister)

        val sharedPref = getSharedPreferences("USER_DATA", MODE_PRIVATE)

        // ================= REAL-TIME VALIDATION =================

        username.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                if (s.toString().trim().isEmpty()) {
                    username.error = "Username wajib diisi"
                } else {
                    username.error = null
                }
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        password.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val passText = s.toString()
                if (passText.isEmpty()) {
                    password.error = "Password wajib diisi"
                } else if (passText.length < 5) {
                    password.error = "Minimal 5 karakter"
                } else {
                    password.error = null
                }
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // ================= LOGIN BUTTON =================

        login.setOnClickListener {

            val userText = username.text.toString().trim()
            val passText = password.text.toString().trim()

            username.error = null
            password.error = null

            var isValid = true

            if (userText.isEmpty()) {
                username.error = "Username wajib diisi"
                isValid = false
            }

            if (passText.isEmpty()) {
                password.error = "Password wajib diisi"
                isValid = false
            }

            if (!isValid) return@setOnClickListener

            val savedUsername = sharedPref.getString("USERNAME", null)
            val savedPassword = sharedPref.getString("PASSWORD", null)

            if (savedUsername == null || savedPassword == null) {
                Toast.makeText(this, "Belum ada akun, silakan register dulu", Toast.LENGTH_SHORT).show()
            }
            else if (userText != savedUsername) {
                username.error = "Username tidak ditemukan"
            }
            else if (passText != savedPassword) {
                password.error = "Password salah"
            }
            else {
                Toast.makeText(this, "Login berhasil", Toast.LENGTH_SHORT).show()

                startActivity(Intent(this, UtamaActivity::class.java))
                finish()
            }
        }

        register.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}