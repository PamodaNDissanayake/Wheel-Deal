package com.example.wheel_deal

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity

class profile : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        try {
            setupClickListeners()
            setupBackPressHandler()
            loadUserData()
        } catch (e: Exception) {
            Toast.makeText(this, "Error loading profile: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun setupClickListeners() {
        // Back button click listener - navigate back to Menu
        findViewById<ImageView>(R.id.btn_back)?.setOnClickListener {
            val intent = Intent(this, Menu::class.java)
            startActivity(intent)
            finish()
        }

        // Edit profile button
        findViewById<ImageView>(R.id.btn_edit_profile)?.setOnClickListener {
            Toast.makeText(this, "Edit profile coming soon", Toast.LENGTH_SHORT).show()
        }

        // Personal Information
        findViewById<LinearLayout>(R.id.menu_personal_info)?.setOnClickListener {
            Toast.makeText(this, "Personal Information", Toast.LENGTH_SHORT).show()
        }

        // My Vehicles
        findViewById<LinearLayout>(R.id.menu_my_vehicles)?.setOnClickListener {
            navigateToMyVehicles()
        }

        // Favorites
        findViewById<LinearLayout>(R.id.menu_favorites)?.setOnClickListener {
            Toast.makeText(this, "Favorites coming soon", Toast.LENGTH_SHORT).show()
        }

        // Settings
        findViewById<LinearLayout>(R.id.menu_settings)?.setOnClickListener {
            Toast.makeText(this, "Settings coming soon", Toast.LENGTH_SHORT).show()
        }

        // Help & Support
        findViewById<LinearLayout>(R.id.menu_help)?.setOnClickListener {
            Toast.makeText(this, "Help & Support coming soon", Toast.LENGTH_SHORT).show()
        }

        // Logout
        findViewById<LinearLayout>(R.id.menu_logout)?.setOnClickListener {
            showLogoutDialog()
        }
    }

    private fun loadUserData() {
        try {
            findViewById<TextView>(R.id.tv_user_name)?.text = "John Doe"
            findViewById<TextView>(R.id.tv_user_email)?.text = "john.doe@example.com"
            findViewById<TextView>(R.id.tv_member_since)?.text = "Member since January 2024"
            findViewById<TextView>(R.id.tv_vehicles_count)?.text = "5"
            findViewById<TextView>(R.id.tv_vehicles_sold)?.text = "2"
            findViewById<TextView>(R.id.tv_rating)?.text = "4.8"
        } catch (e: Exception) {
            Toast.makeText(this, "Error loading user data", Toast.LENGTH_SHORT).show()
        }
    }

    private fun navigateToMyVehicles() {
        try {
            val intent = Intent(this, Sell_Vehicle::class.java)
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "Error opening my vehicles: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showLogoutDialog() {
        try {
            val builder = androidx.appcompat.app.AlertDialog.Builder(this)
            builder.setTitle("Logout")
            builder.setMessage("Are you sure you want to logout?")
            builder.setPositiveButton("Yes") { _, _ ->
                performLogout()
            }
            builder.setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
            }
            builder.show()
        } catch (e: Exception) {
            Toast.makeText(this, "Error showing logout dialog", Toast.LENGTH_SHORT).show()
        }
    }

    private fun performLogout() {
        try {
            val sharedPref = getSharedPreferences("user_session", MODE_PRIVATE)
            with(sharedPref.edit()) {
                clear()
                apply()
            }

            val intent = Intent(this, Login_Screen::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        } catch (e: Exception) {
            Toast.makeText(this, "Error during logout: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupBackPressHandler() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                finish()
            }
        })
    }

    override fun onResume() {
        super.onResume()
        loadUserData()
    }
}