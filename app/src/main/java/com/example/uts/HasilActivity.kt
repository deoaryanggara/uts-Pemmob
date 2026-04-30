package com.example.uts

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class HasilActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hasil)

        // =========================
        // AMBIL DATA DARI FORM
        // =========================
        val nama = intent.getStringExtra("nama")
        val email = intent.getStringExtra("email")
        val hp = intent.getStringExtra("hp")
        val gender = intent.getStringExtra("gender")
        val seminar = intent.getStringExtra("seminar")

        // =========================
        // HUBUNGKAN KE VIEW
        // =========================
        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvEmail = findViewById<TextView>(R.id.tvEmail)
        val tvHp = findViewById<TextView>(R.id.tvHp)
        val tvGender = findViewById<TextView>(R.id.tvGender)
        val tvSeminar = findViewById<TextView>(R.id.tvSeminar)

        val btnHome = findViewById<Button>(R.id.btnHome)

        // =========================
        // SET DATA KE TEXTVIEW
        // =========================
        tvNama.text = "Nama: ${nama ?: "-"}"
        tvEmail.text = "Email: ${email ?: "-"}"
        tvHp.text = "Nomor HP: ${hp ?: "-"}"
        tvGender.text = "Jenis Kelamin: ${gender ?: "-"}"
        tvSeminar.text = "Seminar: ${seminar ?: "-"}"

        // =========================
        // BUTTON KE HOME
        // =========================
        btnHome.setOnClickListener {
            val intent = Intent(this, UtamaActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
            finish()
        }

        // =========================
        // NAVBAR
        // =========================
        val navHome = findViewById<ImageView>(R.id.navHome)
        val navForm = findViewById<ImageView>(R.id.navForm)
        val navHasil = findViewById<ImageView>(R.id.navHasil)

        navHome.setOnClickListener {
            val intent = Intent(this, UtamaActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
            finish()
        }

        navForm.setOnClickListener {
            val intent = Intent(this, FormActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
            finish()
        }

        navHasil.setOnClickListener {

        }

        // =========================
        // WARNA ACTIVE NAV
        // =========================
        navHome.setColorFilter(ContextCompat.getColor(this, R.color.gray_inactive))
        navForm.setColorFilter(ContextCompat.getColor(this, R.color.gray_inactive))
        navHasil.setColorFilter(ContextCompat.getColor(this, R.color.blue_active))
    }
}