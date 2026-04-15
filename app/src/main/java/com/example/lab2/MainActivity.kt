package com.example.lab2

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btn1 = findViewById<Button>(R.id.btnCau1)
        val btn2 = findViewById<Button>(R.id.btnCau2)
        val btn3 = findViewById<Button>(R.id.btnCau3)
        val btn4 = findViewById<Button>(R.id.btnCau4)

        btn1.setOnClickListener {
            startActivity(Intent(this, Cau1Activity::class.java))
        }

        btn2.setOnClickListener {
            startActivity(Intent(this, Cau2Activity::class.java))
        }

        btn3.setOnClickListener {
            startActivity(Intent(this, Cau3Activity::class.java))
        }

        btn4.setOnClickListener {
            startActivity(Intent(this, Cau4Activity::class.java))
        }
    }
}