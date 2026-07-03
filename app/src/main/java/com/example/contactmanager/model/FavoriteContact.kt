package com.example.contactmanager.model

class FavoriteContact(

    name: String,
    phoneNumber: String,
    email: String

) : Contact(name, phoneNumber, email) {

    override fun getContactType(): String {
        return "⭐ Favorite Contact"
    }

    override fun displayInfo(): String {

        return """
            ⭐ Favorite Contact
            
            ${super.displayInfo()}
        """.trimIndent()

    }

}