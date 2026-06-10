// Student Number: st10517110 Full Name: Youssef Emad Shawky Elyshay
package com.example.campsite_commander_app

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Spinner
import android.widget.Switch
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity (toMutableList: Any.() -> Unit): AppCompatActivity() {
    // UI components for adding and displaying shopping list items
    private lateinit var listView: ListView
    private lateinit var tvTotal: TextView
    private lateinit var etItem: EditText
    private lateinit var spinnerCategory: Spinner
    private lateinit var etQuantity: EditText
    private lateinit var etComment: EditText
    private lateinit var btnAdd: Button

    @SuppressLint("UseSwitchCompatOrMaterialCode")
    private lateinit var toggleDark: Switch

    // Parallel arrays for item data storage
    private val itemNames = GearData.itemNames.toMutableList()
    private val itemCategories = GearData.itemCategories.toMutableList()
    private val itemQuantities = GearData.itemQuantities.toMutableList()
    private val itemComments = GearData.itemComments.toMutableList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        @SuppressLint("MissingInflatedId", "MissingSuperCall")
        fun onCreate(@SuppressLint("MissingSuperCall") savedInstanceState: Bundle?) {onCreate(savedInstanceState)
            setContentView(R.layout.activity_main)

            listView = findViewById(R.id.listView)
            tvTotal = findViewById(R.id.tvTotal)
            etItem = findViewById(R.id.etItemName)
            spinnerCategory = findViewById(R.id.spinnerCategory)
            etQuantity = findViewById(R.id.etQuantity)
            etComment = findViewById(R.id.etComment)
            btnAdd = findViewById(R.id.btnAddGear)
            toggleDark = findViewById(R.id.switchDarkMode)
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }
}