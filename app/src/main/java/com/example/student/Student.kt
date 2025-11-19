package com.example.student

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Student : AppCompatActivity() {
    lateinit var date1: EditText
    lateinit var date2: EditText
    lateinit var button: Button
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_student)
        date1=findViewById(R.id.e3)
        date2=findViewById(R.id.e4)
        button=findViewById(R.id.b1)
        button.setOnClickListener {
            var d1 = date1.text.toString()
            var d2 = date2.text.toString()
            if (d1.isEmpty() || d2.isEmpty()) {
                Toast.makeText(this, "please enter dates", Toast.LENGTH_SHORT).show()
            } else if (d1 == d2) {
                Toast.makeText(this, "no penalty", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "pay the penalty 50 ruees", Toast.LENGTH_SHORT).show()
            }
        }
    }
}