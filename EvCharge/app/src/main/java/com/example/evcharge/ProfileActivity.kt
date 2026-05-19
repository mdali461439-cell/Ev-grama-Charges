package com.example.evcharge

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val prefs = getSharedPreferences("EV_PREFS", Context.MODE_PRIVATE)
        val userEmail = prefs.getString("USER_EMAIL", "user@example.com")
        
        findViewById<TextView>(R.id.tvProfileEmail).text = userEmail

        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            // Clear login state
            prefs.edit().clear().apply()

            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        findViewById<Button>(R.id.btnHistory).setOnClickListener {
            startActivity(Intent(this, BookingHistoryActivity::class.java))
        }

        findViewById<Button>(R.id.btnSettings).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        findViewById<Button>(R.id.btnSupport).setOnClickListener {
            startActivity(Intent(this, SupportActivity::class.java))
        }

        findViewById<Button>(R.id.btnVehicles).setOnClickListener {
            startActivity(Intent(this, VehicleActivity::class.java))
        }

        findViewById<Button>(R.id.btnWallet).setOnClickListener {
            startActivity(Intent(this, WalletActivity::class.java))
        }
    }
}
