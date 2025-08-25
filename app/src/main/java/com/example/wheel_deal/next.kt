package com.example.wheel_deal

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class next : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_next)


        var gotoligin=findViewById<android.widget.Button>(R.id.gotologin)
        gotoligin.setOnClickListener {
            val intent=android.content.Intent(this,Login_Screen::class.java)
            startActivity(intent)
            finish()
        }
    }
}