// Student Number: st10517110 Full Name: Youssef Emad Shawky Elshazly
package com.example.campsite_commander_app

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Retrieve data passed from MainActivity
        val name     = intent.getStringExtra("name") ?: "Unknown"
        val category = intent.getStringExtra("category") ?: "Unknown"
        val quantity = intent.getIntExtra("quantity", 0)
        val comment  = intent.getStringExtra("comment") ?: ""

        // Populate detail views
        findViewById<TextView>(R.id.tvDetailName).text     = name
        findViewById<TextView>(R.id.tvDetailCategory).text = "Category: $category"
        findViewById<TextView>(R.id.tvDetailQuantity).text = "Quantity: $quantity"
        findViewById<TextView>(R.id.tvDetailComment).text  =
            if (comment.isNotEmpty()) "Notes: $comment" else "No notes added."

        // Back to Base navigation button
        findViewById<Button>(R.id.btnBackToBase).setOnClickListener {
            finish() // returns to MainActivity via back stack
        }
    }
}