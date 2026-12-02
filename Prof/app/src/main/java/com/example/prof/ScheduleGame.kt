package com.example.prof

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ScheduleGame : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.schedule_game)
        findViewById<ImageView>(R.id.back).setOnClickListener {
            finish()
        }
        val dates = arrayOf(
            "MON, NOV4, 2026",
            "MON, NOV5, 2026",
            "MON, NOV6, 2026",
            "MON, NOV7, 2026",
            "MON, NOV8, 2026",
            "MON, NOV9, 2026",
            "MON, NOV10, 2026",
            "MON, NOV11, 2026"
        )
        val times = arrayOf(
            "12:00 AM", "12:30 AM",
            "1:00 AM", "1:30 AM",
            "2:00 AM", "2:30 AM",
            "3:00 AM", "3:30 AM",
            "4:00 AM", "4:30 AM",
            "5:00 AM", "5:30 AM",
            "6:00 AM", "6:30 AM",
            "7:00 AM", "7:30 AM",
            "8:00 AM", "8:30 AM",
            "9:00 AM", "9:30 AM",
            "10:00 AM", "10:30 AM",
            "11:00 AM", "11:30 AM",
            "12:00 PM", "12:30 PM",
            "1:00 PM", "1:30 PM",
            "2:00 PM", "2:30 PM",
            "3:00 PM", "3:30 PM",
            "4:00 PM", "4:30 PM",
            "5:00 PM", "5:30 PM",
            "6:00 PM", "6:30 PM",
            "7:00 PM", "7:30 PM",
            "8:00 PM", "8:30 PM",
            "9:00 PM", "9:30 PM",
            "10:00 PM", "10:30 PM",
            "11:00 PM", "11:30 PM"
        )
        val dateAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, dates)
        dateAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        val timeAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, times)
        timeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        val spinnerFromDate = findViewById<Spinner>(R.id.spinner_from_date)
        val spinnerFromTime = findViewById<Spinner>(R.id.spinner_from_time)
        val spinnerToDate = findViewById<Spinner>(R.id.spinner_to_date)
        val spinnerToTime = findViewById<Spinner>(R.id.spinner_to_time)
        spinnerFromDate.adapter = dateAdapter // Spinner для From Даты
        spinnerFromTime.adapter = timeAdapter // Spinner для From Времени
        spinnerToDate.adapter = dateAdapter //  Spinner для To Даты
        spinnerToTime.adapter = timeAdapter // Spinner для To Времени
        spinnerFromDate.setSelection(0)
        spinnerFromTime.setSelection(1)
        spinnerToDate.setSelection(5)
        spinnerToTime.setSelection(1)
        val categories = arrayOf("Action", "Adventure", "RPG", "Strategy", "Sports", "Racing") // Категории игр
        val categoryAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        val spinnerCategory = findViewById<Spinner>(R.id.spinner_category)
        spinnerCategory.adapter = categoryAdapter
        findViewById<Button>(R.id.publish).setOnClickListener {
            val gameName = findViewById<EditText>(R.id.game_name).text.toString().trim() // Название Игры
            val winningPrice = findViewById<EditText>(R.id.winning_price).text.toString().trim() // Место, полученное в игре
            val fromDate = spinnerFromDate.selectedItem.toString() // Дата начало
            val toDate = spinnerToDate.selectedItem.toString() // Дата конец
            val fromTime = spinnerFromTime.selectedItem.toString() // Время начало
            val toTime = spinnerToTime.selectedItem.toString() // Время конец
            val category = spinnerCategory.selectedItem.toString() // Категории игр
            if (gameName.isEmpty() || winningPrice.isEmpty()) {
                Toast.makeText(this, "Заполните Game Name и Winning Price!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            Toast.makeText(
                this,
                "Игра: $gameName\nКатегория: $category\n С: $fromDate $fromTime\n По: $toDate $toTime",
                Toast.LENGTH_LONG
            ).show()
            startActivity(android.content.Intent(this, PublishedSuccessful::class.java))
            finish()

        }


    }
}