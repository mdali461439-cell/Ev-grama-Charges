package com.example.evcharge

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StationAdapter(
    private var stations: List<Station>,
    private val onSelect: (Station) -> Unit,
    private val onShowMap: (Station) -> Unit
) : RecyclerView.Adapter<StationAdapter.ViewHolder>() {

    fun updateList(newList: List<Station>) {
        stations = newList
        notifyDataSetChanged()
    }

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvStationName)
        val tvDetails: TextView = view.findViewById(R.id.tvStationDetails)
        val btnSelect: Button = view.findViewById(R.id.btnItemBook)
        val btnMap: Button = view.findViewById(R.id.btnItemMap)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_station, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val station = stations[position]
        holder.tvName.text = station.name
        holder.tvDetails.text = "${station.distance} • ${station.slots} slots available"
        holder.btnSelect.setOnClickListener { onSelect(station) }
        holder.btnMap.setOnClickListener { onShowMap(station) }
    }

    override fun getItemCount() = stations.size
}
