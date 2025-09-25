// file: java/com/example/customprintingapp/RegisterActivity.kt
package com.example.customprintingapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
        val registerButton: Button = findViewById(R.id.register_button)
        val emailEditText: TextInputEditText = findViewById(R.id.email_edit_text_reg)
        val passwordEditText: TextInputEditText = findViewById(R.id.password_edit_text_reg)

        registerButton.setOnClickListener {
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                val sharedPreferences = getSharedPreferences("user_details", Context.MODE_PRIVATE)
                val editor = sharedPreferences.edit()
                editor.putString("user_email", email)
                editor.putString("user_password", password)
                editor.apply()
                Toast.makeText(this, "Registration Successful! Please Login.", Toast.LENGTH_LONG).show()
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Please fill in all fields.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}