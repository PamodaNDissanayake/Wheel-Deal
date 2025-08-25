package com.example.wheel_deal

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AlphaAnimation
import android.view.animation.AnimationSet
import android.view.animation.TranslateAnimation
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Initialize animations
        startAnimations()

        // Auto navigate to next activity after 3 seconds
        Handler(Looper.getMainLooper()).postDelayed({
            navigateToNext()
        }, 3000)
    }

    private fun startAnimations() {
        val logo = findViewById<ImageView>(R.id.imageView)
        val text = findViewById<TextView>(R.id.textView)

        // Logo fade in and slide down animation
        val logoAnimationSet = AnimationSet(true)
        val logoFadeIn = AlphaAnimation(0f, 1f)
        logoFadeIn.duration = 1500
        val logoSlideDown = TranslateAnimation(0f, 0f, -200f, 0f)
        logoSlideDown.duration = 1500
        logoAnimationSet.addAnimation(logoFadeIn)
        logoAnimationSet.addAnimation(logoSlideDown)

        // Text fade in animation with delay
        val textFadeIn = AlphaAnimation(0f, 1f)
        textFadeIn.duration = 1000
        textFadeIn.startOffset = 800

        // Start animations
        logo.startAnimation(logoAnimationSet)
        text.startAnimation(textFadeIn)
    }

    private fun navigateToNext() {
        val intent = Intent(this, next::class.java)
        startActivity(intent)
        finish()
    }
}