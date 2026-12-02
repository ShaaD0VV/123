package com.example.prof

import android.content.Intent
import android.os.Bundle
import android.view.View // <-- Добавили этот импорт (универсальный для всех элементов)
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast
import kotlin.jvm.java

class LandingScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.landing_screen)

        findViewById<ImageView>(R.id.to_schdule).setOnClickListener {
            startActivity(Intent(this, ScheduleGame::class.java))
        }

        findViewById<ImageView>(R.id.to_statistics).setOnClickListener {
            startActivity(Intent(this, Statistics::class.java))
        }

        findViewById<View>(R.id.nav_statictics).setOnClickListener {
            startActivity(Intent(this, Statistics::class.java))
        }

        findViewById<View>(R.id.nav_discover).setOnClickListener {
            Toast.makeText(this, "Discover", Toast.LENGTH_SHORT).show()
        }

        findViewById<View>(R.id.nav_Schedule).setOnClickListener {
            Toast.makeText(this, "Вы уже на Schedule", Toast.LENGTH_SHORT).show()
        }

        findViewById<View>(R.id.nav_chat).setOnClickListener {
            Toast.makeText(this, "Chat", Toast.LENGTH_SHORT).show()
        }

        findViewById<View>(R.id.nav_profile).setOnClickListener {
            startActivity(Intent(this, SideMenu::class.java))
        }
        }
    }