package com.example.supermarketapp

import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.supermarketapp.main.CartActivity
import com.example.supermarketapp.main.CategoryActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import java.util.Locale


abstract class MenuActivity : AppCompatActivity() {

    //το ID του layout της κάθε Activity
    abstract val layoutId: Int

    abstract val navigationMenuItemId: Int

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //  Εφάρμογη της σωστή γλώσσα πριν  το layout
        updateLocale(this)
        setContentView(layoutId)

        //BottomNavigationView
        setupBottomNavigation()
    }

    private fun setupBottomNavigation() {
        // Βρίσκουμε το view από το ID που έχουμε στο activity_categories.xml
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        bottomNavigationView.menu.findItem(navigationMenuItemId)?.isChecked = true

        // listener που θα "ακούει" τα κλικ
        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_offers -> navigateToOffers()
                R.id.nav_categories -> navigateTo(CategoryActivity::class.java)
                R.id.nav_cart -> navigateTo(CartActivity::class.java)
                R.id.nav_language -> toggleLanguage()
                R.id.nav_favourites -> navigateToFavourites()
            }
            true
        }
    }

    //για να μην επαναλαμβάνεις κώδικα
    private fun navigateTo(activityClass: Class<*>) {
        val intent = Intent(this, activityClass)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        startActivity(intent)
    }

    private fun navigateToOffers() {
        val intent = Intent(this, ProductListActivity::class.java).apply {
            putExtra("SHOW_OFFERS", true)
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        startActivity(intent)
    }

    private fun toggleLanguage() {
        val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
        val currentLang = prefs.getString("language", "el") ?: "el"
        val newLang = if (currentLang == "el") "en" else "el"

        prefs.edit().putString("language", newLang).apply()

        recreate()
    }

    private fun navigateToFavourites() {
        val intent = Intent(this, ProductListActivity::class.java).apply {
            putExtra("SHOW_FAVOURITES", true) // Η νέα μας "σημαία"
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        startActivity(intent)
    }

    companion object {
        //αλλάζει τη γλώσσα της εφαρμογής
        fun updateLocale(context: Context) {
            val prefs = context.getSharedPreferences("app_prefs", MODE_PRIVATE)
            val lang = prefs.getString("language", "el") ?: "el"
            val locale = Locale(lang)
            Locale.setDefault(locale)
            val config = Configuration(context.resources.configuration)
            config.setLocale(locale)
            context.resources.updateConfiguration(config, context.resources.displayMetrics)
        }
    }
}