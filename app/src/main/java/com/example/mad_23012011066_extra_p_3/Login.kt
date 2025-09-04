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

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.login)

        var emailid = findViewById<EditText>(R.id.email_idtext)
        var pass = findViewById<EditText>(R.id.password_text)

        var email = intent.getStringExtra("email")
        var password = intent.getStringExtra("password")

        var loginbutton = findViewById<Button>(R.id.login_button).setOnClickListener{
            var emailiderr = emailid.text.toString().trim()
            var passerr = pass.text.toString().trim()

            when{
                emailiderr.isBlank() -> emailid.error = "enter email id"
                passerr.isBlank() -> pass.error = "enter password"
                emailiderr != email -> emailid.error = "email not registered"
                passerr != password -> pass.error = "wrong password"
                else -> {
                    Toast.makeText(this,"login sucessfull",Toast.LENGTH_SHORT).show()
                }
            }
        }

        findViewById<TextView>(R.id.singuptext).setOnClickListener{
            var intent = Intent(this, Sing_up::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.loginpage)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}