package com.example.wheel_deal

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Sign_Up_Screen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up_screen)

        var backLogin = findViewById<android.widget.TextView>(R.id.Back_to_Login1)
        var backLogin2 = findViewById<android.widget.TextView>(R.id.Back_to_Login2)

        val qrClickListener = android.view.View.OnClickListener{
            val intent = android.content.Intent(this, Login_Screen::class.java)
            startActivity(intent)
            finish()
        }

        backLogin.setOnClickListener(qrClickListener)
        backLogin2.setOnClickListener(qrClickListener)

    }
}