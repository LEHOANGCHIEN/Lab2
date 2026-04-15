package com.example.lab2

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Cau3Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cau3)

        // Ánh xạ Button Thoát từ giao diện XML
        val btnExit: Button = findViewById(R.id.btnExit)

        // Thiết lập sự kiện click cho nút Thoát
        btnExit.setOnClickListener {
            // Đóng Activity hiện tại để quay về MainActivity
            finish()
        }
    }
}