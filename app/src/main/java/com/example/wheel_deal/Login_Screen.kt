package com.example.wheel_deal

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Login_Screen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login_screen)

        var gorgister = findViewById<android.widget.TextView>(R.id.button_register)
        gorgister.setOnClickListener {
            val intent = Intent(this, Sign_Up_Screen::class.java)
            startActivity(intent)
            finish()
        }

        var gforgot = findViewById<android.widget.TextView>(R.id.button_forgot)
        gforgot.setOnClickListener {
            val intent = Intent(this, Forgot_Password::class.java)
            startActivity(intent)
            finish()
        }

        var goMenu = findViewById<android.widget.Button>(R.id.button_login)
        goMenu.setOnClickListener {
            val intent = Intent(this, Menu::class.java)
            startActivity(intent)
            finish()
        }
    }
}