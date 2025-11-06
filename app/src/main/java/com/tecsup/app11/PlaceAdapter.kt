package com.tecsup.app11

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.tecsup.app11.model.Place

class PlaceAdapter(
    private val places: List<Place>,
    private val onItemClick: (Place) -> Unit
) : RecyclerView.Adapter<PlaceAdapter.PlaceViewHolder>() {

    inner class PlaceViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image = view.findViewById<ImageView>(R.id.imagePlace)
        val name = view.findViewById<TextView>(R.id.textPlaceName)
        val description = view.findViewById<TextView>(R.id.textPlaceDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlaceViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_place, parent, false)
        return PlaceViewHolder(view)
    }

    override fun onBindViewHolder(holder: PlaceViewHolder, position: Int) {
        val place = places[position]
        holder.image.setImageResource(place.imageResId)
        holder.name.text = place.name
        holder.description.text = place.description

        holder.itemView.setOnClickListener {
            onItemClick(place)
        }
    }

    override fun getItemCount() = places.size
}
