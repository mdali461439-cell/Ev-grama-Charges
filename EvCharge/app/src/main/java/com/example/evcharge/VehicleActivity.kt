package com.example.evcharge

import android.os.Bundle
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class VehicleActivity : AppCompatActivity() {
    private lateinit var adapter: VehicleAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vehicles)

        val rvVehicles = findViewById<RecyclerView>(R.id.rvVehicles)
        adapter = VehicleAdapter(VehicleRepository.getAll())
        
        rvVehicles.layoutManager = LinearLayoutManager(this)
        rvVehicles.adapter = adapter

        findViewById<FloatingActionButton>(R.id.fabAddVehicle).setOnClickListener {
            showAddVehicleDialog()
        }
    }

    private fun showAddVehicleDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Add New Vehicle")

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(50, 40, 50, 10)

        val etModel = EditText(this)
        etModel.hint = "Vehicle Model (e.g. Tesla Model 3)"
        layout.addView(etModel)

        val etPlate = EditText(this)
        etPlate.hint = "Plate Number (e.g. ABC-1234)"
        layout.addView(etPlate)

        builder.setView(layout)

        builder.setPositiveButton("Add") { dialog, _ ->
            val model = etModel.text.toString()
            val plate = etPlate.text.toString()
            
            if (model.isNotEmpty() && plate.isNotEmpty()) {
                VehicleRepository.add(Vehicle(model, plate))
                adapter.notifyItemInserted(VehicleRepository.getAll().size - 1)
                Toast.makeText(this, "$model added successfully", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please fill all details", Toast.LENGTH_SHORT).show()
            }
            dialog.dismiss()
        }
        builder.setNegativeButton("Cancel") { dialog, _ -> dialog.cancel() }

        builder.show()
    }
}
