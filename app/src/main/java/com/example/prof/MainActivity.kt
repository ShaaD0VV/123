package com.example.prof
import com.gaametime.app.SessionManager
import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import android.widget.Button
class MainActivity : AppCompatActivity() {
    private lateinit var etFullName: EditText
    private lateinit var etUsername: EditText
    private lateinit var etPhone: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var etBegButton: Button
    private lateinit var btnCreateAccount: MaterialButton
    private lateinit var tvLogin: TextView
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.hide()
        sessionManager = SessionManager(this)

        etFullName = findViewById(R.id.full_name)
        etUsername = findViewById(R.id.user_name)
        etBegButton = findViewById<Button>(R.id.beg_button)
        etPhone = findViewById(R.id.your_phone)
        etEmail = findViewById(R.id.email)
        etPassword = findViewById(R.id.password)
        etConfirmPassword = findViewById(R.id.confirm_password)

        btnCreateAccount = findViewById(R.id.create_account_button)
        tvLogin = findViewById(R.id.Login_ac)

        btnCreateAccount.setOnClickListener {
            performRegistration()
        }

        tvLogin.setOnClickListener {
            startActivity(Intent(this, Login::class.java)) // При нажатии перекидывает на Login
            finish()
        }

        findViewById<ImageView>(R.id.google).setOnClickListener {
            Toast.makeText(this, "Google signup", Toast.LENGTH_SHORT).show()
        }

        findViewById<ImageView>(R.id.facebook).setOnClickListener {
            Toast.makeText(this, "Facebook signup", Toast.LENGTH_SHORT).show()
        }
        findViewById<Button>(R.id.beg_button).setOnClickListener {
            startActivity(Intent(this, SplashScreen::class.java))
        }
    }

    private fun performRegistration() {
        val fullName = etFullName.text.toString().trim()
        val username = etUsername.text.toString().trim()
        val phone = etPhone.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()
        val confirmPassword = etConfirmPassword.text.toString().trim()

        if (fullName.isEmpty()) {
            etFullName.error = "Full name is required"
            etFullName.requestFocus()
            return // Если не заполнил имя, выкидывает ошибку
        }

        if (username.isEmpty()) {
            etUsername.error = "Username is required"
            etUsername.requestFocus()
            return // Если не заполнил ник, выкидывает ошибку
        }

        if (phone.isEmpty()) {
            etPhone.error = "Phone number is required"
            etPhone.requestFocus()
            return // Если не заполнил телефон, выкидывает ошибку
        }

        if (email.isEmpty()) {
            etEmail.error = "Email is required"
            etEmail.requestFocus()
            return // Если не заполнил email, выкидывает ошибку
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Invalid email format"
            etEmail.requestFocus()
            return // Если почта не стандартного вида (Без @) выдает ошибку
        }

        if (password.isEmpty()) {
            etPassword.error = "Password is required"
            etPassword.requestFocus()
            return // Если не заполнил пароль, выдает ошибку
        }

        if (password.length < 6) {
            etPassword.error = "Password must be at least 6 characters"
            etPassword.requestFocus()
            return // Если пароль меньше 6 символов, выдает ошибку
        }

        if (password != confirmPassword) {
            etConfirmPassword.error = "Passwords do not match"
            etConfirmPassword.requestFocus()
            return // Если поля Password и ConfirmPassword разные, выдает ошибку
        }

        btnCreateAccount.isEnabled = false
        btnCreateAccount.text = "Creating Account..."

        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({

            val userId = "user_${System.currentTimeMillis()}"

            sessionManager.saveLoginData(userId, fullName, email)

            btnCreateAccount.isEnabled = true
            btnCreateAccount.text = "Create Account"

            Toast.makeText(this, "Account created successfully!", Toast.LENGTH_SHORT).show()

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