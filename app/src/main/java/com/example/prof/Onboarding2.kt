package com.example.prof

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
class Onboarding2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.onboarding2)
        findViewById<TextView>(R.id.skip2).setOnClickListener {
            startActivity(Intent(this, Onboarding3::class.java))
        }
    }
}