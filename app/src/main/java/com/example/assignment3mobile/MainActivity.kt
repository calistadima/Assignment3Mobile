package com.example.assignment3mobile

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etNim = findViewById<EditText>(R.id.etNim)
        val spinner = findViewById<Spinner>(R.id.spinnerProdi)
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        val btn = findViewById<Button>(R.id.btnSubmit)

        val hobiIds = listOf(
            R.id.h1, R.id.h2, R.id.h3,
            R.id.h4, R.id.h5, R.id.h6
        )

        val prodi = arrayOf(
            "Pilih Prodi",
            "Informatika","Elektro","Sipil",
            "Mesin","Industri","Arsitek"
        )

        val adapter = ArrayAdapter(
            this,
            R.layout.spinner_item,
            prodi
        )

        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item)

        spinner.adapter = adapter

        // 🔥 LIMIT CHECKBOX MAX 2
        hobiIds.forEach { id ->
            val cb = findViewById<CheckBox>(id)
            cb.setOnCheckedChangeListener { _, _ ->
                val selected = hobiIds.count {
                    findViewById<CheckBox>(it).isChecked
                }

                hobiIds.forEach {
                    val checkbox = findViewById<CheckBox>(it)
                    checkbox.isEnabled = selected < 2 || checkbox.isChecked
                }
            }
        }

        btn.setOnClickListener {

            val nama = etNama.text.toString().trim()
            val nim = etNim.text.toString().trim()

            // ✅ VALIDASI
            if (nama.isEmpty()) {
                etNama.error = "Nama wajib diisi"
                etNama.requestFocus()
                return@setOnClickListener
            }

            if (nim.isEmpty()) {
                etNim.error = "NIM wajib diisi"
                etNim.requestFocus()
                return@setOnClickListener
            }

            if (spinner.selectedItemPosition == 0) {
                Toast.makeText(this, "Pilih prodi dulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 🔥 FIX: CEK RADIO BUTTON
            val genderId = radioGroup.checkedRadioButtonId
            if (genderId == -1) {
                Toast.makeText(this, "Pilih jenis kelamin", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val gender = findViewById<RadioButton>(genderId).text.toString()

            val hobi = hobiIds.mapNotNull {
                val cb = findViewById<CheckBox>(it)
                if (cb.isChecked) cb.text.toString() else null
            }.joinToString(", ")

            val user = User(
                nama,
                nim,
                spinner.selectedItem.toString(),
                gender,
                hobi
            )

            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("DATA_USER", user)
            startActivity(intent)
        }
    }
}