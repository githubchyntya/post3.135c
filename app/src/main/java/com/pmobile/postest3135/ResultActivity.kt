package com.pmobile.postest3135

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
// Baris 'import compose' yang salah sudah dihapus dari sini
import com.pmobile.postest3135.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mengambil semua data yang dikirim dari MainActivity
        val fullName = intent.getStringExtra("EXTRA_FULLNAME")
        val username = intent.getStringExtra("EXTRA_USERNAME")
        val age = intent.getStringExtra("EXTRA_AGE")
        val email = intent.getStringExtra("EXTRA_EMAIL")
        val gender = intent.getStringExtra("EXTRA_GENDER")

        // Membuat teks hasil yang akan ditampilkan
        val resultText = """
            HASIL PENDAFTARAN:
            
            Nama Lengkap: $fullName
            Username: $username
            Umur: $age tahun
            Email: $email
            Jenis Kelamin: $gender
        """.trimIndent()

        // Menampilkan semua data ke satu TextView agar rapi
        binding.hasilTextView.text = resultText
    }
}
