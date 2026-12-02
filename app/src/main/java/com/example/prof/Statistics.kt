package com.example.prof

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class Statistics : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.statistics)

        findViewById<ImageView>(R.id.back).setOnClickListener {
            startActivity(Intent(this, LandingScreen::class.java))
        }
        }
    }
