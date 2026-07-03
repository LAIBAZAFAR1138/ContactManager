package com.example.contactmanager.model

abstract class BaseContact {

    abstract fun getContactType(): String

    abstract fun displayInfo(): String

}