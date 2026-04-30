package com.example.uts

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class FormActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        val nama = findViewById<EditText>(R.id.etNama)
        val email = findViewById<EditText>(R.id.etEmail)
        val hp = findViewById<EditText>(R.id.etHP)
        val spinner = findViewById<Spinner>(R.id.spinnerSeminar)
        val checkbox = findViewById<CheckBox>(R.id.cbSetuju)
        val btn = findViewById<Button>(R.id.btnDaftar)
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroupGender)

        // ================= SPINNER =================
        val listSeminar = arrayOf(
            "Pilih Seminar",
            "AI & Machine Learning",
            "UI/UX Design",
            "Web Development",
            "Cyber Security",
            "Data Science"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            listSeminar
        )

        spinner.adapter = adapter

        // ================= TEXT WATCHER HELPER =================
        fun simpleWatcher(after: (String) -> Unit): TextWatcher {
            return object : TextWatcher {
                override fun afterTextChanged(s: Editable?) {
                    after(s.toString())
                }
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            }
        }

        // ================= VALIDASI =================
        nama.addTextChangedListener(simpleWatcher {
            nama.error = if (it.isEmpty()) "Nama wajib diisi" else null
        })

        email.addTextChangedListener(simpleWatcher {
            email.error = when {
                it.isEmpty() -> "Email wajib diisi"
                !Patterns.EMAIL_ADDRESS.matcher(it).matches() -> "Email tidak valid"
                else -> null
            }
        })

        hp.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val text = s.toString()

                if (text.isEmpty()) {
                    hp.error = "Nomor HP wajib diisi"
                    return
                }

                if (!text.matches(Regex("^[0-9]+$"))) {
                    hp.error = "Hanya boleh angka"
                    return
                }

                if (!text.startsWith("08")) {
                    hp.error = "Harus diawali 08"
                } else if (text.length < 10 || text.length > 13) {
                    hp.error = "Panjang 10-13 digit"
                } else {
                    hp.error = null
                }
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // ================= BUTTON =================
        btn.setOnClickListener {

            val namaText = nama.text.toString().trim()
            val emailText = email.text.toString().trim()
            val hpText = hp.text.toString().trim()

            // AMBIL GENDER
            val gender = when (radioGroup.checkedRadioButtonId) {
                -1 -> ""
                else -> findViewById<RadioButton>(radioGroup.checkedRadioButtonId).text.toString()
            }

            var isValid = true

            if (namaText.isEmpty()) {
                nama.error = "Nama wajib diisi"
                isValid = false
            }

            if (emailText.isEmpty()) {
                email.error = "Email wajib diisi"
                isValid = false
            } else if (!Patterns.EMAIL_ADDRESS.matcher(emailText).matches()) {
                email.error = "Email tidak valid"
                isValid = false
            }

            if (hpText.isEmpty()) {
                hp.error = "Nomor HP wajib diisi"
                isValid = false
            } else if (!hpText.matches(Regex("^[0-9]+$"))) {
                hp.error = "Hanya boleh angka"
                isValid = false
            } else if (!hpText.startsWith("08")) {
                hp.error = "Harus diawali 08"
                isValid = false
            } else if (hpText.length < 10 || hpText.length > 13) {
                hp.error = "Panjang 10-13 digit"
                isValid = false
            }

            // VALIDASI GENDER
            if (gender.isEmpty()) {
                Toast.makeText(this, "Pilih jenis kelamin", Toast.LENGTH_SHORT).show()
                isValid = false
            }

            if (spinner.selectedItemPosition == 0) {
                Toast.makeText(this, "Pilih seminar terlebih dahulu", Toast.LENGTH_SHORT).show()
                isValid = false
            }

            if (!checkbox.isChecked) {
                Toast.makeText(this, "Harus menyetujui data", Toast.LENGTH_SHORT).show()
                isValid = false
            }

            if (!isValid) return@setOnClickListener

            // ================= DIALOG =================
            AlertDialog.Builder(this)
                .setTitle("Konfirmasi")
                .setMessage("Apakah data yang Anda isi sudah benar?")
                .setPositiveButton("Ya") { _, _ ->
                    val intent = Intent(this, HasilActivity::class.java)
                    intent.putExtra("nama", namaText)
                    intent.putExtra("email", emailText)
                    intent.putExtra("hp", hpText)
                    intent.putExtra("gender", gender) //
                    intent.putExtra("seminar", spinner.selectedItem.toString())
                    startActivity(intent)
                }
                .setNegativeButton("Tidak") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
        }

        // ================= NAVBAR =================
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
            // lagi di sini
        }

        navHasil.setOnClickListener {
            val intent = Intent(this, HasilActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
            finish()
        }

        navHome.setColorFilter(ContextCompat.getColor(this, R.color.gray_inactive))
        navForm.setColorFilter(ContextCompat.getColor(this, R.color.blue_active))
        navHasil.setColorFilter(ContextCompat.getColor(this, R.color.gray_inactive))
    }
}