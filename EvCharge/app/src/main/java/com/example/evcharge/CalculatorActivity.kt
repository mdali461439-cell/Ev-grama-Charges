package com.example.evcharge

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class CalculatorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculator)

        val etCapacity = findViewById<TextInputEditText>(R.id.etCapacity)
        val etCurrent = findViewById<TextInputEditText>(R.id.etCurrentPerc)
        val etTarget = findViewById<TextInputEditText>(R.id.etTargetPerc)
        val btnCalc = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnCalc.setOnClickListener {
            val cap = etCapacity.text.toString().toDoubleOrNull()
            val current = etCurrent.text.toString().toDoubleOrNull()
            val target = etTarget.text.toString().toDoubleOrNull()

            if (cap != null && current != null && target != null) {
                if (target > current) {
                    val energyNeeded = cap * (target - current) / 100
                    val rate = 0.35 // $0.35 per kWh
                    val cost = energyNeeded * rate
                    
                    tvResult.visibility = View.VISIBLE
                    tvResult.text = String.format("Estimated Cost: $%.2f", cost)
                } else {
                    Toast.makeText(this, "Target must be higher than current", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please enter all values", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
