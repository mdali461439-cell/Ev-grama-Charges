package com.example.evcharge

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton

class StationDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_station_detail)

        val stationName = intent.getStringExtra("STATION_NAME") ?: "EV Station"
        findViewById<TextView>(R.id.tvDetailName).text = stationName

        findViewById<ExtendedFloatingActionButton>(R.id.fabBookNow).setOnClickListener {
            val intent = Intent(this, BookingActivity::class.java)
            intent.putExtra("STATION_NAME", stationName)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnGetDirections).setOnClickListener {
            val gmmIntentUri = Uri.parse("google.navigation:q=$stationName")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")
            if (mapIntent.resolveActivity(packageManager) != null) {
                startActivity(mapIntent)
            } else {
                // Open in browser if Google Maps app is not installed
                val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps/search/?api=1&query=$stationName"))
                startActivity(browserIntent)
            }
        }
    }
}
