package com.example.evcharge

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class StatusActivity : AppCompatActivity() {
    private var progressStatus = 0
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_status)

        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)
        val tvPercentage = findViewById<TextView>(R.id.tvPercentage)
        val btnDone = findViewById<Button>(R.id.btnDone)

        btnDone.isEnabled = false

        // Simulate Charging Animation
        Thread {
            while (progressStatus < 100) {
                progressStatus += 1
                handler.post {
                    progressBar.progress = progressStatus
                    tvPercentage.text = "$progressStatus%"
                    if (progressStatus == 100) {
                        tvStatus.text = getString(R.string.charging_complete)
                        btnDone.isEnabled = true
                        
                        // Save the new battery level
                        val prefs = getSharedPreferences("EV_PREFS", Context.MODE_PRIVATE)
                        prefs.edit().putInt("BATTERY_LEVEL", 100).apply()
                    }
                }
                try {
                    Thread.sleep(100) // Adjust speed here
                } catch (e: InterruptedException) {
                    e.printStackTrace()
                }
            }
        }.start()

        btnDone.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
    }
}
