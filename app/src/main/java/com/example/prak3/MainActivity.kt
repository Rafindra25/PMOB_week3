package com.example.prak3

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.*
import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity() {

    private lateinit var etFullName: EditText
    private lateinit var etUsername: EditText
    private lateinit var etAge: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var rgGender: RadioGroup
    private lateinit var btnSubmit: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etFullName = findViewById(R.id.etFullName)
        etUsername = findViewById(R.id.etUsername)
        etAge = findViewById(R.id.etAge)
        etEmail = findViewById(R.id.etEmail)
        rgGender = findViewById(R.id.rgGender)
        etPassword = findViewById(R.id.etPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        btnSubmit = findViewById(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            validateForm()
        }
    }

    private fun validateForm() {
        val fullName = etFullName.text.toString().trim()
        val username = etUsername.text.toString().trim()
        val age = etAge.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString()
        val confirmPassword = etConfirmPassword.text.toString()
        val genderId = rgGender.checkedRadioButtonId

        when {
            fullName.isEmpty() || username.isEmpty() || age.isEmpty() ||
                    email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || genderId == -1 -> {
                showDialog("Terdapat kolom yang kosong!")
            }

            password != confirmPassword -> {
                showDialog("Konfirmasi password salah!")
            }

            else -> {
                // Ambil teks dari radio button
                val selectedGender = findViewById<RadioButton>(genderId).text.toString()

                // Buat Intent ke ResultActivity
                val intent = Intent(this, ResultActivity::class.java)
                intent.putExtra("FULLNAME", fullName)
                intent.putExtra("USERNAME", username)
                intent.putExtra("AGE", age)
                intent.putExtra("EMAIL", email)
                intent.putExtra("GENDER", selectedGender)

                // Jalankan activity
                startActivity(intent)
            }
        }
    }

    private fun showDialog(message: String) {
        AlertDialog.Builder(this)
            .setTitle("Informasi")
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }
}
