package com.example.evcharge

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.MapView
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MapActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var mapView: MapView
    private var googleMap: GoogleMap? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_map)

        mapView = findViewById(R.id.mapView)
        mapView.onCreate(savedInstanceState)
        mapView.getMapAsync(this)

        findViewById<FloatingActionButton>(R.id.fabBack).setOnClickListener {
            finish()
        }
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        
        enableMyLocation()

        // Sample charging stations
        val stations = listOf(
            LatLng(37.7749, -122.4194) to "GreenCharge Central",
            LatLng(37.7849, -122.4094) to "EcoVolt Plaza",
            LatLng(37.7649, -122.4294) to "PowerUp Hub",
            LatLng(37.8049, -122.4394) to "Spark City Station",
            LatLng(37.7549, -122.4494) to "VoltPoint North"
        )

        for (station in stations) {
            googleMap?.addMarker(MarkerOptions().position(station.first).title(station.second))
        }

        val targetStationName = intent.getStringExtra("STATION_NAME")
        if (targetStationName != null) {
            val target = stations.find { it.second == targetStationName }
            if (target != null) {
                googleMap?.moveCamera(CameraUpdateFactory.newLatLngZoom(target.first, 15f))
            } else {
                googleMap?.moveCamera(CameraUpdateFactory.newLatLngZoom(stations[0].first, 12f))
            }
        } else if (stations.isNotEmpty()) {
            googleMap?.moveCamera(CameraUpdateFactory.newLatLngZoom(stations[0].first, 12f))
        }
    }

    private fun enableMyLocation() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            == PackageManager.PERMISSION_GRANTED) {
            googleMap?.isMyLocationEnabled = true
        } else {
            ActivityCompat.requestPermissions(this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                LOCATION_PERMISSION_REQUEST_CODE)
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                enableMyLocation()
            } else {
                Toast.makeText(this, "Location permission denied", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        mapView.onResume()
    }

    override fun onPause() {
        super.onPause()
        mapView.onPause()
    }

    override fun onDestroy() {
        super.onDestroy()
        mapView.onDestroy()
    }

    override fun onLowMemory() {
        super.onLowMemory()
        mapView.onLowMemory()
    }

    companion object {
        private const val LOCATION_PERMISSION_REQUEST_CODE = 1
    }
}
