package com.example.prof

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.gaametime.app.SessionManager

class Login : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText

    private lateinit var btnLogin: MaterialButton
    private lateinit var tvCreateAccount: TextView
    private lateinit var tvForgotPassword: TextView
    private lateinit var etBeginButton: Button
    private lateinit var ibGoogle: android.widget.ImageView
    private lateinit var ibFacebook: android.widget.ImageView
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login)

        supportActionBar?.hide()
        sessionManager = SessionManager(this)

        etEmail = findViewById(R.id.email)
        etPassword = findViewById(R.id.password)
        etBeginButton = findViewById(R.id.begin_button)
        btnLogin = findViewById(R.id.login_button)
        tvCreateAccount = findViewById(R.id.create_ac)
        tvForgotPassword = findViewById(R.id.forgot_password)
        ibGoogle = findViewById(R.id.google)
        ibFacebook = findViewById(R.id.facebook)


        btnLogin.setOnClickListener {
            performLogin()
        }

        tvCreateAccount.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        tvForgotPassword.setOnClickListener {
            Toast.makeText(this, "Forgot Password clicked", Toast.LENGTH_SHORT).show()
        }

        ibGoogle.setOnClickListener {
            Toast.makeText(this, "Google login", Toast.LENGTH_SHORT).show()
        }

        ibFacebook.setOnClickListener {
            Toast.makeText(this, "Facebook login", Toast.LENGTH_SHORT).show()
        }
        findViewById<Button>(R.id.begin_button).setOnClickListener {
            startActivity(Intent(this, SplashScreen::class.java))
        }
    }

    private fun performLogin() {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()

        // Валидация
        if (email.isEmpty()) {
            etEmail.error = "Email is required"
            etEmail.requestFocus()
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Invalid email format"
            etEmail.requestFocus()
            return
        }

        if (password.isEmpty()) {
            etPassword.error = "Password is required"
            etPassword.requestFocus()
            return
        }

        if (password.length < 6) {
            etPassword.error = "Password must be at least 6 characters"
            etPassword.requestFocus()
            return
        }

        btnLogin.isEnabled = false
        btnLogin.text = "Logging in..."
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({

            val userId = "user_12345"
            val userName = email.substringBefore("@")
            val userEmail = email

            // Сохраняем данные сессии
            sessionManager.saveLoginData(userId, userName, userEmail)

            btnLogin.isEnabled = true
            btnLogin.text = "Let's Combat!"

            Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show()

            // Переход на Landing Screen
            navigateToLanding()

        }, 1500)
    }

    private fun navigateToLanding() {
        val intent = Intent(this, LandingScreen::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}