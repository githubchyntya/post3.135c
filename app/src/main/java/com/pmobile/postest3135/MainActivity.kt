package com.pmobile.postest3135

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private var submittedData: Bundle? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 🔹 Inisialisasi komponen form
        val etFullname = findViewById<EditText>(R.id.etFullname)
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etUmur = findViewById<EditText>(R.id.etUmur)
        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val btnLihatHasil = findViewById<Button>(R.id.btnLihatHasil)

        // 🔹 Tombol Submit
        btnSubmit.setOnClickListener {
            val fullname = etFullname.text.toString()
            val username = etUsername.text.toString()
            val email = etEmail.text.toString()
            val umur = etUmur.text.toString()
            val selectedGenderId = rgGender.checkedRadioButtonId
            val password = etPassword.text.toString()
            val confirmPassword = etConfirmPassword.text.toString()

            // Validasi input kosong
            if (fullname.isEmpty() || username.isEmpty() || email.isEmpty() || umur.isEmpty() ||
                selectedGenderId == -1 || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Semua field harus diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validasi password
            if (password != confirmPassword) {
                Toast.makeText(this, "Password tidak cocok!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Ambil gender
            val selectedGender = findViewById<RadioButton>(selectedGenderId).text.toString()

            // Simpan data
            submittedData = Bundle().apply {
                putString("fullname", fullname)
                putString("username", username)
                putString("email", email)
                putString("umur", umur)
                putString("gender", selectedGender)
                putString("password", password)
            }

            Toast.makeText(this, "Berhasil Submit!", Toast.LENGTH_SHORT).show()
        }

        // 🔹 Tombol Lihat Hasil
        btnLihatHasil.setOnClickListener {
            if (submittedData != null) {
                val intent = Intent(this, SecondActivity::class.java)
                intent.putExtras(submittedData!!)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Belum ada data yang disubmit!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}