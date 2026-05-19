package com.example.evcharge

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class BookingHistoryAdapter(private val bookings: List<Booking>) :
    RecyclerView.Adapter<BookingHistoryAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvStation: TextView = view.findViewById(R.id.tvHistoryStation)
        val tvDetails: TextView = view.findViewById(R.id.tvHistoryDetails)
        val tvAmount: TextView = view.findViewById(R.id.tvHistoryAmount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_booking_history, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val booking = bookings[position]
        holder.tvStation.text = booking.stationName
        holder.tvDetails.text = "${booking.vehicleNumber} • ${booking.date} at ${booking.time}"
        holder.tvAmount.text = booking.amount
    }

    override fun getItemCount() = bookings.size
}
