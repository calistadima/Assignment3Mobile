package com.example.assignment3mobile

import android.os.Build
import android.os.Bundle
import android.widget.TextView
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val btnBack = findViewById<Button>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }

        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvNim = findViewById<TextView>(R.id.tvNim)
        val tvProdi = findViewById<TextView>(R.id.tvProdi)
        val tvGender = findViewById<TextView>(R.id.tvGender)
        val tvHobi = findViewById<TextView>(R.id.tvHobi)

        val user = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("DATA_USER", User::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<User>("DATA_USER")
        }

        user?.let {
            tvNama.text = "💖 Nama: ${it.nama}"
            tvNim.text = "🎓 NIM: ${it.nim}"
            tvProdi.text = "📚 Prodi: ${it.prodi}"
            tvGender.text = "👗 Gender: ${it.gender}"
            tvHobi.text = "✨ Hobi: ${it.hobi}"
        }
    }
}