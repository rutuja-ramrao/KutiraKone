package com.example.kutirakone

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etPhone: EditText
    private lateinit var btnLogin: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etName = findViewById(R.id.etName)
        etPhone = findViewById(R.id.etPhone)
        btnLogin = findViewById(R.id.btnLogin)

        btnLogin.setOnClickListener {

            val name = etName.text.toString().trim()
            val phone = etPhone.text.toString().trim()

            if (name.isEmpty() || phone.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please enter all details",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                // SAVE USER DATA
                val prefs = getSharedPreferences("user_data", MODE_PRIVATE)

                prefs.edit()
                    .putString("name", name)
                    .putString("phone", phone)
                    .putBoolean("isLoggedIn", true)
                    .apply()

                Toast.makeText(
                    this,
                    "Login Successful",
                    Toast.LENGTH_SHORT
                ).show()

                // OPEN PROFILE PAGE
                startActivity(
                    Intent(this, HomeActivity::class.java)
                )

                finish()
            }
        }
    }
}