package com.example.contactmanager.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.contactmanager.R
import com.example.contactmanager.model.Contact

class ContactAdapter(

    private val contactList: ArrayList<Contact>

) : RecyclerView.Adapter<ContactAdapter.ContactViewHolder>() {

    class ContactViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val tvName: TextView = itemView.findViewById(R.id.tvName)

        val tvPhone: TextView = itemView.findViewById(R.id.tvPhone)

        val tvEmail: TextView = itemView.findViewById(R.id.tvEmail)

        val tvType: TextView = itemView.findViewById(R.id.tvType)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {

        val view = LayoutInflater.from(parent.context)

            .inflate(R.layout.item_contact, parent, false)

        return ContactViewHolder(view)

    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {

        val contact = contactList[position]

        holder.tvName.text = "👤 ${contact.getName()}"

        holder.tvPhone.text = "📞 ${contact.getPhoneNumber()}"

        holder.tvEmail.text = "📧 ${contact.getEmail()}"

        holder.tvType.text = contact.getContactType()

    }

    override fun getItemCount(): Int {

        return contactList.size

    }

}