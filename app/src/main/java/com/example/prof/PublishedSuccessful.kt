package com.example.prof

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class PublishedSuccessful : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.published_successful)
        findViewById <ImageView>(R.id.close).setOnClickListener {
            startActivity(Intent(this, LandingScreen::class.java)) // При нажатии на кнопку Закрытия перекидывает на Landing Screen
        }
        findViewById <Button>(R.id.btn_statistics).setOnClickListener {
            startActivity(Intent(this, Statistics::class.java))
            finishAffinity()  // При нажатии на кнопку Statistics перекидывает на Statistics

        }
    }
}