package com.example.contactmanager.model

open class Contact(

    private var name: String,
    private var phoneNumber: String,
    private var email: String

) : BaseContact() {

    // Getters

    fun getName() = name

    fun getPhoneNumber() = phoneNumber

    fun getEmail() = email


    // Setters

    fun setName(name: String) {
        this.name = name
    }

    fun setPhoneNumber(phoneNumber: String) {
        this.phoneNumber = phoneNumber
    }

    fun setEmail(email: String) {
        this.email = email
    }

    override fun getContactType(): String {
        return "Normal Contact"
    }

    override fun displayInfo(): String {

        return """
            Name : $name
            Phone : $phoneNumber
            Email : $email
        """.trimIndent()

    }

}