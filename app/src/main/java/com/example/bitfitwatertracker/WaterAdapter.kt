
package com.example.bitfitwatertracker

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class WaterAdapter(
    private var entries: List<WaterEntry>
) : RecyclerView.Adapter<WaterAdapter.WaterViewHolder>() {

    class WaterViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val glassesText: TextView =
            itemView.findViewById(R.id.glassesText)

        val dateText: TextView =
            itemView.findViewById(R.id.dateText)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): WaterViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_water_entry, parent, false)

        return WaterViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: WaterViewHolder,
        position: Int
    ) {
        val entry = entries[position]

        holder.glassesText.text =
            "💧 ${entry.glasses} glasses of water"

        holder.dateText.text = entry.date
    }

    override fun getItemCount(): Int = entries.size

    fun updateEntries(newEntries: List<WaterEntry>) {
        entries = newEntries
        notifyDataSetChanged()
    }
}
