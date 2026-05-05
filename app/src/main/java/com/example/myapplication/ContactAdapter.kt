package com.example.myapplication

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ContactAdapter(
    private val contacts: List<Contact>,
    private val onContactClick: (Contact) -> Unit
) : RecyclerView.Adapter<ContactAdapter.ContactViewHolder>() {

    inner class ContactViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView   = itemView.findViewById(R.id.tvContactName)
        val tvPhone: TextView  = itemView.findViewById(R.id.tvContactPhone)
        val tvAvatar: TextView = itemView.findViewById(R.id.tvAvatar)
    }

    // Paleta de colores para los avatares
    private val avatarColors = listOf(
        "#E53935", "#8E24AA", "#1E88E5", "#00897B",
        "#F4511E", "#3949AB", "#039BE5", "#43A047"
    )

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_contact, parent, false)
        return ContactViewHolder(view)
    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
        val contact = contacts[position]
        holder.tvName.text  = contact.name
        holder.tvPhone.text = contact.phone

        // Primera letra del nombre como avatar
        holder.tvAvatar.text = contact.name.first().uppercaseChar().toString()
        (holder.tvAvatar.background as? android.graphics.drawable.GradientDrawable)
            ?.setColor(Color.parseColor(avatarColors[position % avatarColors.size]))

        holder.itemView.setOnClickListener { onContactClick(contact) }
    }

    override fun getItemCount(): Int = contacts.size
}
