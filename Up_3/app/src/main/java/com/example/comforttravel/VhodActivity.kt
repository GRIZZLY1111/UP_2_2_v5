package com.example.comforttravel

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class VhodActivity : AppCompatActivity() {
    private val PREFS_NAME = "auth"
    private val KEY_EMAIL = "user_email"
    private val KEY_PASSWORD = "user_password"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vhod)

        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)

        val btnEnter = findViewById<Button>(R.id.btn_enter)
        val etEmail = findViewById<EditText>(R.id.et_email)
        val etPassword = findViewById<EditText>(R.id.et_pass)

        val hasAccount = prefs.contains(KEY_EMAIL)

        btnEnter.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!hasAccount) {
                with(prefs.edit()) {
                    putString(KEY_EMAIL, email)
                    putString(KEY_PASSWORD, password)
                    apply()
                }
                val intent = Intent(this@VhodActivity, MenuActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                val savedEmail = prefs.getString(KEY_EMAIL, "") ?: ""
                val savedPassword = prefs.getString(KEY_PASSWORD, "") ?: ""

                if (email == savedEmail && password == savedPassword) {
                    val intent = Intent(this@VhodActivity, MenuActivity::class.java)
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this, "Неверный логин или пароль", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}