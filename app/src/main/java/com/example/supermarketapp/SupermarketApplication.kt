package com.example.supermarketapp

import android.app.Application
import com.example.supermarketapp.db.SupermarketDatabase

class SupermarketApplication : Application() {
    val database: SupermarketDatabase by lazy { SupermarketDatabase.getDatabase(this) }
}