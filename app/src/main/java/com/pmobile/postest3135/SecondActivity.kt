package com.pmobile.postest3135

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val fullname = intent.getStringExtra("fullname")
        val username = intent.getStringExtra("username")
        val email = intent.getStringExtra("email")
        val umur = intent.getStringExtra("umur")
        val gender = intent.getStringExtra("gender")

        findViewById<TextView>(R.id.tvFullname).text = "Full Name: $fullname"
        findViewById<TextView>(R.id.tvUsername).text = "Username: $username"
        findViewById<TextView>(R.id.tvEmail).text = "Email: $email"
        findViewById<TextView>(R.id.tvAge).text = "Age: $umur"
        findViewById<TextView>(R.id.tvGender).text = "Gender: $gender"
    }
}