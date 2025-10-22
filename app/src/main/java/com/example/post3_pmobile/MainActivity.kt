package com.example.post3_pmobile

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.post3_pmobile.ResultActivity.Companion.DATA_JK
import com.example.post3_pmobile.ResultActivity.Companion.DATA_NAMA
import com.example.post3_pmobile.ResultActivity.Companion.DATA_EMAIL
import com.example.post3_pmobile.ResultActivity.Companion.DATA_UMUR
import com.example.post3_pmobile.ResultActivity.Companion.DATA_USERNAME
import com.example.post3_pmobile.ResultActivity.Companion.DATA_PASSWORD
import com.example.post3_pmobile.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)

        binding.apply {
            tombolsubmit.setOnClickListener {

                val nama = isinama.text.toString().trim()
                val username = isiusername.text.toString().trim()
                val email = isiemail.text.toString().trim()
                val umur = isiumur.text.toString().trim()
                val password = isipassword.text.toString().trim()
                val confirmPassword = isiconfirm.text.toString().trim()

                var jenisKelamin = ""

                // --- VALIDASI INPUT DASAR ---
                if (nama.isEmpty() || username.isEmpty() || email.isEmpty() || umur.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                    Toast.makeText(this@MainActivity, "Semua field wajib diisi!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                if (!rdb1.isChecked && !rdb2.isChecked) {
                    Toast.makeText(this@MainActivity, "Pilih jenis kelamin Anda!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                if (password != confirmPassword) {
                    Toast.makeText(this@MainActivity, "Password Tidak Cocok!", Toast.LENGTH_SHORT).show()
                    isipassword.setText("")
                    isiconfirm.setText("")
                    return@setOnClickListener
                }

                // --- LOGIKA JENIS KELAMIN ---
                if (rdb1.isChecked){
                    jenisKelamin = "Laki-laki"
                } else if(rdb2.isChecked){
                    jenisKelamin = "Perempuan"
                }

                // --- PROSES DAN KIRIM DATA ---
                val intent = Intent(this@MainActivity, ResultActivity::class.java)
                intent.putExtra(DATA_NAMA, nama)
                intent.putExtra(DATA_USERNAME, username)
                intent.putExtra(DATA_EMAIL, email)
                intent.putExtra(DATA_UMUR, umur)
                intent.putExtra(DATA_JK, jenisKelamin)
                intent.putExtra(DATA_PASSWORD, password)

                startActivity(intent)
            }
        }
    }
}