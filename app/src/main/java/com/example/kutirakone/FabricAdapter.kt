package com.example.kutirakone

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class FabricAdapter(private val list: List<Fabric>) :
    RecyclerView.Adapter<FabricAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.imgFabric)
        val material: TextView = view.findViewById(R.id.txtMaterial)
        val price: TextView = view.findViewById(R.id.txtPrice)
        val btnRequest: Button = view.findViewById(R.id.btnRequest)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_fabric, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val fabric = list[position]

        // Set data
        holder.material.text = fabric.material
        holder.price.text = "₹ ${fabric.price}"

        // Load image
        Glide.with(holder.itemView.context)
            .load(fabric.imageUrl)
            .into(holder.image)

        // Request button
        holder.btnRequest.setOnClickListener {

            val phone = fabric.phone

            if (phone.isNullOrEmpty()) {
                Toast.makeText(
                    holder.itemView.context,
                    "No contact available",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                val intent = Intent(Intent.ACTION_DIAL)
                intent.data = Uri.parse("tel:$phone")
                holder.itemView.context.startActivity(intent)
            }
        }
    }
}