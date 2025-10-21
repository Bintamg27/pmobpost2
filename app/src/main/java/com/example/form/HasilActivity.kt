package com.example.form

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class HasilActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hasil)

        val tvHasilNama = findViewById<TextView>(R.id.tvHasilNama)
        val tvHasilUsername = findViewById<TextView>(R.id.tvHasilUsername)
        val tvHasilUmur = findViewById<TextView>(R.id.tvHasilUmur)
        val tvHasilEmail = findViewById<TextView>(R.id.tvHasilEmail)
        val tvHasilGender = findViewById<TextView>(R.id.tvHasilGender)


        val nama = intent.getStringExtra("nama")
        val username = intent.getStringExtra("username")
        val umur = intent.getStringExtra("umur")
        val email = intent.getStringExtra("email")
        val gender = intent.getStringExtra("gender")


        tvHasilNama.text = nama
        tvHasilUsername.text = username
        tvHasilUmur.text = umur
        tvHasilEmail.text = email
        tvHasilGender.text = gender
    }
}
