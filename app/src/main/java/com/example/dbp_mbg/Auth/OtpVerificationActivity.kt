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

class OtpVerificationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_otp_verification)

        val etOtpCode = findViewById<EditText>(R.id.etOtpCode)
        val btnVerifyOtp = findViewById<Button>(R.id.btnVerifyOtp)

        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)

        btnVerifyOtp.setOnClickListener {
            val code = etOtpCode.text.toString().trim()
            if (code == "1234") {
                sharedPref.edit()
                    .putBoolean("isLogin", true)
                    .apply()

                AlertDialog.Builder(this)
                    .setTitle("Verifikasi Berhasil")
                    .setMessage("Akun DBP-MBG Anda telah aktif dan terverifikasi!")
                    .setPositiveButton("Lanjut ke Aplikasi") { _, _ ->
                        val intent = Intent(this, MainActivity::class.java)
                        startActivity(intent)
                        finish()
                    }
                    .show()
            } else {
                Toast.makeText(this, "Kode OTP salah! Gunakan kode: 1234", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
