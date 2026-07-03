package com.example.contactmanager

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.contactmanager.adapter.ContactAdapter
import com.example.contactmanager.databinding.ActivityMainBinding
import com.example.contactmanager.model.Contact
import com.example.contactmanager.model.FavoriteContact
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val contactList = ArrayList<Contact>()

    private lateinit var adapter: ContactAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()

        binding.btnAdd.setOnClickListener {
            addContact()
        }

        binding.btnShow.setOnClickListener {
            showContacts()
        }
    }

    private fun setupRecyclerView() {

        adapter = ContactAdapter(contactList)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        binding.recyclerView.adapter = adapter
    }

    private fun addContact() {

        val name = binding.etName.text.toString().trim()

        val phone = binding.etPhone.text.toString().trim()

        val email = binding.etEmail.text.toString().trim()

        if (name.isEmpty()) {
            binding.etName.error = "Enter Name"
            return
        }

        if (phone.isEmpty()) {
            binding.etPhone.error = "Enter Phone"
            return
        }

        if (email.isEmpty()) {
            binding.etEmail.error = "Enter Email"
            return
        }

        val contact =
            if (contactList.size % 2 == 0) {
                FavoriteContact(name, phone, email)
            } else {
                Contact(name, phone, email)
            }

        contactList.add(contact)

        Snackbar.make(
            binding.root,
            "Contact Added Successfully",
            Snackbar.LENGTH_SHORT
        ).show()

        clearFields()
    }

    private fun showContacts() {

        adapter.notifyDataSetChanged()

        Toast.makeText(
            this,
            "${contactList.size} Contacts Loaded",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun clearFields() {

        binding.etName.text?.clear()

        binding.etPhone.text?.clear()

        binding.etEmail.text?.clear()

        binding.etName.requestFocus()
    }
}