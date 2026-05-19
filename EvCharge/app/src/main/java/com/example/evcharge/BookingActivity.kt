package com.example.evcharge

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BookingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking)

        findViewById<Button>(R.id.btnBookNow).setOnClickListener {
            Toast.makeText(this, "Slot Booked Successfully!", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, PaymentActivity::class.java))
        }
    }
}
