package com.utama.tugasmandiri

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    // Deklarasi variabel dengan lateinit agar bisa diinisialisasi di onCreate
    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var etKonfirmasi: EditText
    private lateinit var btnRegister: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // Inisialisasi komponen berdasarkan ID di XML 
        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        etKonfirmasi= findViewById(R.id.etKonfirmasi)
        btnRegister= findViewById(R.id.btnRegister)

        // Logika saat tombol Simpan / Register ditekan
        btnRegister.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val konfirmasi = etKonfirmasi.text.toString().trim()

            // 1. Validasi: Field tidak boleh kosong
            if (username.isEmpty() || password.isEmpty() || konfirmasi.isEmpty()) {
                Toast.makeText(this, "Username dan Password tidak boleh kosong!",
                    Toast.LENGTH_SHORT).show()
            }
            // 2. Validasi: Password dan Konfirmasi harus sama
            else if (password != konfirmasi) {
                Toast.makeText(this, "Password tidak cocok!",
                    Toast.LENGTH_SHORT).show()
            }
            // 3. Jika validasi sukses, kembali ke LoginActivity
            else {
                Toast.makeText(this, "Registrasi Berhasil!",
                    Toast.LENGTH_SHORT).show()

                // Menggunakan Intent Eksplisit untuk kembali ke LoginActivity
                val intent = Intent(this, LoginActivity::class.java)
                startActivity(intent)
                finish() // Menutup RegisterActivity agar tidak menumpuk di backstack
            }
        }
    }
}