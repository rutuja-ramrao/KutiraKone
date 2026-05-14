package com.example.kutirakone

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        bottomNav.selectedItemId = R.id.nav_home

        bottomNav.setOnItemSelectedListener {

            when (it.itemId) {

                R.id.nav_home -> {
                    true
                }

                R.id.nav_explore -> {

                    startActivity(Intent(this, MainActivity::class.java))
                    true
                }

                R.id.nav_upload -> {

                    startActivity(Intent(this, UploadActivity::class.java))
                    true
                }

                R.id.nav_about -> {

                    startActivity(Intent(this, AboutActivity::class.java))
                    true
                }

                R.id.nav_profile -> {

                    startActivity(Intent(this, AccountActivity::class.java))
                    true
                }

                else -> false
            }
        }
    }
}