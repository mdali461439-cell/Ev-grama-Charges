package com.example.evcharge

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class WalletActivity : AppCompatActivity() {
    private var balance = 45.50
    private lateinit var tvBalance: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_wallet)

        tvBalance = findViewById(R.id.tvWalletBalance)
        updateBalanceUI()

        findViewById<Button>(R.id.btnAddMoney).setOnClickListener {
            showAddMoneyDialog()
        }
    }

    private fun showAddMoneyDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Add Money to Wallet")

        val input = EditText(this)
        input.hint = "Enter amount"
        input.inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
        builder.setView(input)

        builder.setPositiveButton("Add") { dialog, _ ->
            val amountStr = input.text.toString()
            if (amountStr.isNotEmpty()) {
                val amount = amountStr.toDouble()
                balance += amount
                updateBalanceUI()
                Toast.makeText(this, "Successfully added $$amount", Toast.LENGTH_SHORT).show()
            }
            dialog.dismiss()
        }
        builder.setNegativeButton("Cancel") { dialog, _ -> dialog.cancel() }

        builder.show()
    }

    private fun updateBalanceUI() {
        tvBalance.text = "$${String.format("%.2f", balance)}"
    }
}
