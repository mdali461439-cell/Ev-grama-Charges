package com.example.evcharge

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        findViewById<Button>(R.id.btnFindStations).setOnClickListener {
            startActivity(Intent(this, StationActivity::class.java))
        }

        findViewById<Button>(R.id.btnBookSlotHome).setOnClickListener {
            startActivity(Intent(this, BookingActivity::class.java))
        }

        findViewById<Button>(R.id.btnLogoutHome).setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
