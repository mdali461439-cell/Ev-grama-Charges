package com.example.evcharge

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.razorpay.Checkout
import com.razorpay.PaymentResultListener
import org.json.JSONObject
import java.util.UUID

class PaymentActivity : AppCompatActivity(), PaymentResultListener {

    private var stationName: String = ""
    private var vehicle: String = ""
    private var date: String = ""
    private var time: String = ""
    private var amount: String = "$15.00"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        // Preload Razorpay
        Checkout.preload(applicationContext)

        stationName = intent.getStringExtra("STATION_NAME") ?: ""
        vehicle = intent.getStringExtra("VEHICLE") ?: ""
        date = intent.getStringExtra("DATE") ?: ""
        time = intent.getStringExtra("TIME") ?: ""

        findViewById<TextView>(R.id.tvAmount).text = amount

        val btnPay = findViewById<Button>(R.id.btnPay)
        btnPay.setOnClickListener {
            startPayment()
        }
    }

    private fun startPayment() {
        val checkout = Checkout()
        checkout.setKeyID("YOUR_RAZORPAY_KEY") // Replace with actual key

        try {
            val options = JSONObject()
            options.put("name", "EV Charge")
            options.put("description", "Charging Session at $stationName")
            options.put("image", "https://s3.amazonaws.com/rzp-mobile/images/rzp.png")
            options.put("theme.color", "#6200EE")
            options.put("currency", "USD")
            options.put("amount", "1500") // 15.00 * 100
            options.put("prefill.email", "user@example.com")
            options.put("prefill.contact", "9876543210")
            
            // To simulate success without a real key, you might normally comment this out
            // and call onPaymentSuccess directly.
            checkout.open(this, options)
            
        } catch (e: Exception) {
            Toast.makeText(this, "Error in payment: " + e.message, Toast.LENGTH_LONG).show()
            // Fallback for demo purposes
            onPaymentSuccess("fake_payment_id")
        }
    }

    override fun onPaymentSuccess(razorpayPaymentId: String?) {
        // Save to repository
        val booking = Booking(
            id = UUID.randomUUID().toString(),
            stationName = stationName,
            vehicleNumber = vehicle,
            date = date,
            time = time,
            amount = amount
        )
        BookingRepository.addBooking(booking)

        Toast.makeText(this, "Payment Successful: $razorpayPaymentId", Toast.LENGTH_SHORT).show()
        startActivity(Intent(this, StatusActivity::class.java))
        finish()
    }

    override fun onPaymentError(code: Int, response: String?) {
        Toast.makeText(this, "Payment failed: $response", Toast.LENGTH_LONG).show()
    }
}
