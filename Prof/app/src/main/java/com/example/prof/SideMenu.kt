package com.example.prof

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView
import com.gaametime.app.SessionManager

class SideMenu : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView
    private lateinit var sessionManager: SessionManager

    private fun updateNavHeader() {
        val headerView = navigationView.getHeaderView(0)
        val tvUserName = headerView.findViewById<TextView>(R.id.user_name)
        val tvPlayerLevel = headerView.findViewById<TextView>(R.id.level)
        val ivProfilePicture = headerView.findViewById<ImageView>(R.id.nav_profile)

        tvUserName.text = sessionManager.getUserName()
        tvPlayerLevel.text = "Gold Player" // Можно получать из базы данных
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.side_menu)
        findViewById<LinearLayout>(R.id.schedule).setOnClickListener {
            startActivity(Intent(this, ScheduleGame::class.java)) // При нажатии перекидывает на ScheduleGame
        }
        findViewById<LinearLayout>(R.id.statistics).setOnClickListener {
            startActivity(Intent(this, Statistics::class.java)) // При нажатии перекидывает на Statistics
        }
        findViewById<LinearLayout>(R.id.logout).setOnClickListener {
            startActivity(Intent(this, Login::class.java)) // При нажатии перекидывает на Login
            }
        findViewById<ImageView>(R.id.close).setOnClickListener {
            startActivity(Intent(this, LandingScreen::class.java)) // При нажатии перекидывает на LandingScreen
        }
        }

    private fun showLogoutDialog() {
        AlertDialog.Builder(this)
            .setTitle("Logout")
            .setMessage("Are you sure you want to logout?")
            .setPositiveButton("Yes") { _, _ ->
                performLogout()
            }
            .setNegativeButton("No", null)
            .show()
    }

    private fun performLogout() {
        sessionManager.logout()
        val intent = Intent(this, Login::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show()
    }

    }
