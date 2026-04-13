package com.utama.tugasmandiri

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    // Deklarasi variabel komponen
    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var btnRegistrasi: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        btnRegistrasi = findViewById(R.id.btnRegistrasi)


        // 1. Logika Tombol Login
        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            // Validasi input tidak boleh kosong
            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Username dan Password tidak boleh kosong!",
                    Toast.LENGTH_SHORT).show()
            } else {
                // Tampilkan pesan sukses
                Toast.makeText(this, "Login Berhasil!",
                    Toast.LENGTH_SHORT).show()

                // Navigasi ke Halaman Utama (MainActivity) dengan membawa data Username [4]
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("username", username)
                startActivity(intent)
            }
        }

        // 2. Logika Tombol Registrasi
        btnRegistrasi.setOnClickListener {
            // Menggunakan Intent Eksplisit untuk pindah ke RegisterActivity
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}