package com.example.lab2

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText

class Cau2Activity : AppCompatActivity() {
    lateinit var edtCMND: EditText
    lateinit var edtSDT: EditText
    lateinit var edtDiaChi: EditText
    lateinit var btnLamLai: Button
    lateinit var btnCapNhat: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cau2)

        edtCMND = findViewById(R.id.editCMND)
        edtSDT = findViewById(R.id.editSDT)
        edtDiaChi = findViewById(R.id.editDiaChi)
        btnLamLai = findViewById(R.id.btnLamLai)

        btnLamLai.setOnClickListener {
            edtCMND.setText("")
            edtSDT.setText("")
            edtDiaChi.setText("")
        }
    }
}