package com.example.post3_pmobile

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
// Import yang tidak perlu dihapus
import com.example.post3_pmobile.databinding.ActivityResultBinding // <--- DIPERBAIKI

class ResultActivity : AppCompatActivity() {
    // Nama class binding harus sesuai dengan layout XML: activity_result -> ActivityResultBinding
    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inisialisasi binding
        binding = ActivityResultBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)

        // Ambil data yang dikirim melalui Intent
        val nama = intent.getStringExtra(DATA_NAMA)
        val username = intent.getStringExtra(DATA_USERNAME)
        val email = intent.getStringExtra(DATA_EMAIL)
        val umur = intent.getStringExtra(DATA_UMUR)
        val jk = intent.getStringExtra(DATA_JK)
        // Password tidak perlu ditampilkan, tapi konstanta-nya tetap ada.

        binding.apply {
            hasiloutput1.text = nama
            hasiloutput2.text = username
            hasiloutput3.text = email
            hasiloutput4.text = umur
            hasiloutput5.text = jk
        }
    }

    companion object{
        // Konstanta untuk kunci data Intent
        const val DATA_NAMA = "data_nama"
        const val DATA_USERNAME = "data_username"
        const val DATA_EMAIL = "data_email"
        const val DATA_UMUR = "data_umur"
        const val DATA_JK = "data_jk"
        const val DATA_PASSWORD = "data_password"
    }
}