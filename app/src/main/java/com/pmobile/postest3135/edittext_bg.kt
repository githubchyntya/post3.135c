package com.pmobile.postest3135

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.EditText
import android.widget.Button

class edittextt : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edittext_bg)

        val fullName = findViewById<EditText>(R.id.fullNameInput)
        val username = findViewById<EditText>(R.id.usernameInput)
        val age = findViewById<EditText>(R.id.ageInput)
        val email = findViewById<EditText>(R.id.emailInput)
        val gender = findViewById<EditText>(R.id.genderInput)
        val submit = findViewById<Button>(R.id.submitButton)

        submit.setOnClickListener {
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("fullName", fullName.text.toString())
            intent.putExtra("username", username.text.toString())
            intent.putExtra("age", age.text.toString())
            intent.putExtra("email", email.text.toString())
            intent.putExtra("gender", gender.text.toString())
            startActivity(intent)
        }
    }
}
