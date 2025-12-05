package com.example.comforttravel

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class TravelAdapter(
    private val onDelete: (Travel) -> Unit
) : ListAdapter<Travel, TravelAdapter.VH>(TravelDiff()) {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        fun bind(travel: Travel, onDelete: (Travel) -> Unit) {
            itemView.findViewById<TextView>(R.id.tv_title).text = travel.title
            itemView.findViewById<TextView>(R.id.tv_dest).text = travel.destination
            itemView.findViewById<TextView>(R.id.tv_date).text = travel.startDate
            itemView.findViewById<ImageButton>(R.id.btn_delete).setOnClickListener {
                onDelete(travel)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_travel, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(getItem(position), onDelete)
    }
}

class TravelDiff : DiffUtil.ItemCallback<Travel>() {
    override fun areItemsTheSame(old: Travel, new: Travel) = old.id == new.id
    override fun areContentsTheSame(old: Travel, new: Travel) = old == new
}