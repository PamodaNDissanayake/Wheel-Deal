package com.example.wheel_deal

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity

class Menu : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        try {
            setupClickListeners()
            setupBackPressHandler()
        } catch (e: Exception) {
            Toast.makeText(this, "Error loading menu: ${e.message}", Toast.LENGTH_LONG).show()
        }

        // Vehicle details click listener
        var goDetails = findViewById<LinearLayout>(R.id.vehicald)
        goDetails?.setOnClickListener {
            val intent = Intent(this, Car_details::class.java)
            startActivity(intent)
        }
    }

    private fun setupClickListeners() {
        findViewById<ImageView>(R.id.btn_back)?.setOnClickListener {
            var intent = Intent(this, Login_Screen::class.java)
            startActivity(intent)
            finish()
        }



        // Bottom Navigation Click Listeners
        findViewById<LinearLayout>(R.id.nav_home)?.setOnClickListener {
            // Already on home/menu page
            Toast.makeText(this, "You are already on Home", Toast.LENGTH_SHORT).show()
        }

        // Sell Vehicle Navigation
        findViewById<LinearLayout>(R.id.nav_sell_vehicle)?.setOnClickListener {
            navigateToSellVehicle()
        }

        // View Profile Navigation
        findViewById<LinearLayout>(R.id.nav_view_profile)?.setOnClickListener {
            navigateToProfile()
        }
    }



    private fun navigateToSellVehicle() {
        try {
            val intent = Intent(this, Sell_Vehicle::class.java)
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "Error opening sell vehicle: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun navigateToProfile() {
        try {
            val intent = Intent(this, profile::class.java)
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "Error opening profile: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupBackPressHandler() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                // Handle back press - you can customize this behavior
                finish()
            }
        })
    }

    override fun onResume() {
        super.onResume()
        // Update navigation state if needed
        updateNavigationState()
    }

    private fun updateNavigationState() {
        // Highlight current navigation item (Home)
        findViewById<LinearLayout>(R.id.nav_home)?.setBackgroundResource(R.drawable.menu_button_bg)
    }
}
