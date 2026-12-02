package com.example.prof

import android.os.Bundle
import android.content.Intent
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class Onboarding1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.onboarding1)
        findViewById<TextView>(R.id.skip1).setOnClickListener {
            startActivity(Intent(this, Onboarding2::class.java))
        }
    }
}
