package com.example.mad_23012011066_extra_p_3

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class Sing_up : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.sing_up)

        var name = findViewById<EditText>(R.id.editTextText)
        var phone = findViewById<EditText>(R.id.editTextNumberPassword2)
        var city = findViewById<EditText>(R.id.editTextNumberPassword)
        var email = findViewById<EditText>(R.id.emailtext)
        var password = findViewById<EditText>(R.id.passtext)
        var conpass = findViewById<EditText>(R.id.conpasstext)

        var registerbutton = findViewById<Button>(R.id.button).setOnClickListener{
            var nameerr = name.text.toString().trim()
            var phoneerr = phone.text.toString().trim()
            var cityerr = city.text.toString().trim()
            var emailerr = email.text.toString().trim()
            var passworderr = password.text.toString().trim()
            var conpasserr = conpass.text.toString().trim()

            when{
                nameerr.isBlank() -> name.error = "enter your name"
                phoneerr.isBlank() -> phone.error = "enter your phone number"
                cityerr.isBlank() -> city.error = "enter your city"
                emailerr.isBlank() -> email.error = "enter you email"
                passworderr.isBlank() -> password.error = "enter password"
                conpasserr.isBlank() -> conpass.error = "confirm the password"
                passworderr != conpasserr -> conpass.error = "password mismatched"
                else -> {
                    var intent = Intent(this, Login::class.java)
                    intent.putExtra("email",emailerr)
                    intent.putExtra("password",passworderr)
                    Toast.makeText(this,"signup Successfull",Toast.LENGTH_SHORT).show()
                    startActivity(intent)
                }
            }
        }

        var loginbutton = findViewById<TextView>(R.id.Logintext).setOnClickListener{
            var intent = Intent(this, Login::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.singuppage1)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}