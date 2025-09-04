package com.example.mad_23012011066_extra_p_3

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.mainpage)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainpage1)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<Button>(R.id.mainloginbu).setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
            Toast.makeText(this, "Login clicked", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.mainsignupbu).setOnClickListener {
            val intent = Intent(this, Sing_up::class.java)
            startActivity(intent)
            Toast.makeText(this, "sing clicked", Toast.LENGTH_SHORT).show()
        }
    }
}
