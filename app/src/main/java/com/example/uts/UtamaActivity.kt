package com.example.uts

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class UtamaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_utama)

        // =========================
        // AMBIL DATA USER
        // =========================
        val tvHello = findViewById<TextView>(R.id.tvHello)

        val sharedPref = getSharedPreferences("USER_DATA", MODE_PRIVATE)
        val username = sharedPref.getString("USERNAME", "User")

        tvHello.text = "Hello $username!"

        // =========================
        // NAVBAR
        // =========================
        val navHome = findViewById<ImageView>(R.id.navHome)
        val navForm = findViewById<ImageView>(R.id.navForm)
        val navHasil = findViewById<ImageView>(R.id.navHasil)

        // =========================
        // BUTTON
        // =========================
        val btnDaftar = findViewById<Button>(R.id.buttonDaftar)

        // =========================
        // NAVIGATION LOGIC
        // =========================

        // HOME (lagi di halaman ini, jadi gak ngapa-ngapain)
        navHome.setOnClickListener {
            // do nothing
        }

        // KE FORM
        navForm.setOnClickListener {
            startActivity(Intent(this, FormActivity::class.java))
        }

        // KE HASIL
        navHasil.setOnClickListener {
            startActivity(Intent(this, HasilActivity::class.java))
        }

        // BUTTON DAFTAR → KE FORM
        btnDaftar.setOnClickListener {
            startActivity(Intent(this, FormActivity::class.java))
        }

        // =========================
        // WARNA NAVBAR (ACTIVE)
        // =========================
        navHome.setColorFilter(ContextCompat.getColor(this, R.color.blue_active))
        navForm.setColorFilter(ContextCompat.getColor(this, R.color.gray_inactive))
        navHasil.setColorFilter(ContextCompat.getColor(this, R.color.gray_inactive))
    }
}