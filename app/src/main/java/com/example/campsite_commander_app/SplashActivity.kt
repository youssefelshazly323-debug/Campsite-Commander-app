// Student Number: st10517110 Full Name: Youssef Emad Shawky Elshazly
package com.example.campsite_commander_app

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {

    @SuppressLint("SetTextI18n", "MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Display the Campsite Commander logo text
        val logo = findViewById<TextView>(R.id.tvLogo)
        logo.text = "Campsite Commander"

        // Transition to Main Screen after 3000ms using a loop-based delay
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 3000)
    }
}