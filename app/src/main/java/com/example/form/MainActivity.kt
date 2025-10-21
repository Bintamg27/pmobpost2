package com.example.form

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {


    private lateinit var etNamaLengkap: EditText
    private lateinit var etUsername: EditText
    private lateinit var etUmur: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var etKonfirmasiPassword: EditText
    private lateinit var rgGender: RadioGroup
    private lateinit var btnDaftar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Hubungkan semua elemen dengan ID di XML
        etNamaLengkap = findViewById(R.id.etNamaLengkap)
        etUsername = findViewById(R.id.etUsername)
        etUmur = findViewById(R.id.etUmur)
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        etKonfirmasiPassword = findViewById(R.id.etKonfirmasiPassword)
        rgGender = findViewById(R.id.rgGender)
        btnDaftar = findViewById(R.id.btnDaftar)


        btnDaftar.setOnClickListener {
            val nama = etNamaLengkap.text.toString()
            val username = etUsername.text.toString()
            val umur = etUmur.text.toString()
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()
            val konfirmasiPassword = etKonfirmasiPassword.text.toString()


            val selectedGenderId = rgGender.checkedRadioButtonId
            val gender = if (selectedGenderId != -1) {
                findViewById<RadioButton>(selectedGenderId).text.toString()
            } else {
                "Belum dipilih"
            }


            if (password != konfirmasiPassword) {
                etKonfirmasiPassword.error = "Password tidak sama!"
                return@setOnClickListener
            }


            val intent = Intent(this, HasilActivity::class.java)
            intent.putExtra("nama", nama)
            intent.putExtra("username", username)
            intent.putExtra("umur", umur)
            intent.putExtra("email", email)
            intent.putExtra("gender", gender)
            startActivity(intent)
        }
    }
}
