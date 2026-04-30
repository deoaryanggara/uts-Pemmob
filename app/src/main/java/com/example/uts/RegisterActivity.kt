package com.example.uts

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val username = findViewById<EditText>(R.id.etUsername)
        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)
        val register = findViewById<Button>(R.id.btnRegister)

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

        email.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val emailText = s.toString().trim()

                if (emailText.isEmpty()) {
                    email.error = "Email wajib diisi"
                } else if (!Patterns.EMAIL_ADDRESS.matcher(emailText).matches()) {
                    email.error = "Format email tidak valid"
                } else {
                    email.error = null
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

        // ================= REGISTER BUTTON =================

        register.setOnClickListener {

            val userText = username.text.toString().trim()
            val emailText = email.text.toString().trim()
            val passText = password.text.toString().trim()

            username.error = null
            email.error = null
            password.error = null

            var isValid = true

            if (userText.isEmpty()) {
                username.error = "Username wajib diisi"
                isValid = false
            }

            if (emailText.isEmpty()) {
                email.error = "Email wajib diisi"
                isValid = false
            } else if (!Patterns.EMAIL_ADDRESS.matcher(emailText).matches()) {
                email.error = "Format email tidak valid"
                isValid = false
            }

            if (passText.isEmpty()) {
                password.error = "Password wajib diisi"
                isValid = false
            } else if (passText.length < 5) {
                password.error = "Password minimal 5 karakter"
                isValid = false
            }

            if (!isValid) return@setOnClickListener

            val savedUsername = sharedPref.getString("USERNAME", null)

            if (userText == savedUsername) {
                username.error = "Username sudah digunakan"
            } else {
                val editor = sharedPref.edit()
                editor.putString("USERNAME", userText)
                editor.putString("EMAIL", emailText)
                editor.putString("PASSWORD", passText)
                editor.apply()

                Toast.makeText(this, "Register berhasil", Toast.LENGTH_SHORT).show()

                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
        }
    }
}