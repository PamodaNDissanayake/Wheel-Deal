package com.example.wheel_deal

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

class contactSellor : AppCompatActivity() {

    private lateinit var btnBack: ImageButton
    private lateinit var btnCall: Button
    private lateinit var btnWhatsapp: Button
    private lateinit var btnSendMessage: Button
    private lateinit var btnSaveContact: Button
    private lateinit var btnReport: Button
    private lateinit var etMessage: TextInputEditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contact_sellor)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initializeViews()
        setupClickListeners()
    }

    private fun initializeViews() {
        btnBack = findViewById(R.id.btn_back)
        btnCall = findViewById(R.id.btn_call)
        btnWhatsapp = findViewById(R.id.btn_whatsapp)
        btnSendMessage = findViewById(R.id.btn_send_message)
        btnSaveContact = findViewById(R.id.btn_save_contact)
        btnReport = findViewById(R.id.btn_report)
        etMessage = findViewById(R.id.et_message)
    }

    private fun setupClickListeners() {
        btnBack.setOnClickListener {
            finish()
        }

        btnCall.setOnClickListener {
            makePhoneCall("0711940334")
        }

        btnWhatsapp.setOnClickListener {
            openWhatsApp("0711940334", "Hi, I'm interested in your Suzuki A-star 2011. Is it still available?")
        }

        btnSendMessage.setOnClickListener {
            sendMessage()
        }

        btnSaveContact.setOnClickListener {
            saveContact()
        }

        btnReport.setOnClickListener {
            reportSeller()
        }
    }

    private fun makePhoneCall(phoneNumber: String) {
        try {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:$phoneNumber")
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "Unable to make call", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openWhatsApp(phoneNumber: String, message: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW)
            val url = "https://api.whatsapp.com/send?phone=94${phoneNumber.substring(1)}&text=${Uri.encode(message)}"
            intent.data = Uri.parse(url)
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "WhatsApp not installed", Toast.LENGTH_SHORT).show()
        }
    }

    private fun sendMessage() {
        val message = etMessage.text.toString().trim()
        if (message.isEmpty()) {
            Toast.makeText(this, "Please enter a message", Toast.LENGTH_SHORT).show()
            return
        }

        // Here you would typically send the message to your backend
        Toast.makeText(this, "Message sent successfully!", Toast.LENGTH_SHORT).show()
        etMessage.text?.clear()
    }

    private fun saveContact() {
        try {
            val intent = Intent(Intent.ACTION_INSERT)
            intent.type = "vnd.android.cursor.dir/contact"
            intent.putExtra("name", "Pamoda Dissanayake")
            intent.putExtra("phone", "0711940334")
            intent.putExtra("email", "pamoda@example.com")
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "Unable to save contact", Toast.LENGTH_SHORT).show()
        }
    }

    private fun reportSeller() {
        Toast.makeText(this, "Report submitted. Thank you for helping keep our community safe.", Toast.LENGTH_LONG).show()
    }
}