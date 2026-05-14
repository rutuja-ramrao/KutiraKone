package com.example.kutirakone

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AccountActivity : AppCompatActivity() {

    private lateinit var loginSection: LinearLayout
    private lateinit var profileSection: LinearLayout

    private lateinit var tvName: TextView
    private lateinit var tvPhone: TextView

    private lateinit var btnLogin: Button
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_account)

        loginSection = findViewById(R.id.loginSection)
        profileSection = findViewById(R.id.profileSection)

        tvName = findViewById(R.id.tvName)
        tvPhone = findViewById(R.id.tvPhone)

        btnLogin = findViewById(R.id.btnLogin)
        btnLogout = findViewById(R.id.btnLogout)

        checkLoginState()

        btnLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        btnLogout.setOnClickListener {

            val prefs = getSharedPreferences("user_data", MODE_PRIVATE)

            prefs.edit()
                .clear()
                .apply()

            checkLoginState()
        }
    }

    override fun onResume() {
        super.onResume()
        checkLoginState()
    }

    private fun checkLoginState() {

        val prefs = getSharedPreferences("user_data", MODE_PRIVATE)

        val isLoggedIn = prefs.getBoolean("isLoggedIn", false)

        if (isLoggedIn) {

            val name = prefs.getString("name", "")
            val phone = prefs.getString("phone", "")

            loginSection.visibility = View.GONE
            profileSection.visibility = View.VISIBLE

            tvName.text = "Name: $name"
            tvPhone.text = "Phone: $phone"

        } else {

            loginSection.visibility = View.VISIBLE
            profileSection.visibility = View.GONE
        }
    }
}