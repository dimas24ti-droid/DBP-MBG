package com.example.dbp_mbg.Auth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.dbp_mbg.MainActivity
import com.example.dbp_mbg.R

class AuthActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            setContentView(R.layout.activity_auth)

            val etUsername = findViewById<EditText>(R.id.etUsername)
            val etPassword = findViewById<EditText>(R.id.etPassword)
            val btnLogin = findViewById<Button>(R.id.btnLogin)
            val btnGoToRegister = findViewById<Button>(R.id.btnGoToRegister)

            val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)

            btnGoToRegister?.setOnClickListener {
                startActivity(Intent(this, RegisterActivity::class.java))
            }

            btnLogin?.setOnClickListener {
                try {
                    val username = etUsername?.text?.toString()?.trim() ?: "admin"
                    
                    sharedPref.edit()
                        .putBoolean("isLogin", true)
                        .putString("username", username.ifEmpty { "admin" })
                        .apply()

                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    finish()

                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(this, "Error Login: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
