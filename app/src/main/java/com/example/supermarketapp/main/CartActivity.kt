package com.example.supermarketapp.main

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.supermarketapp.model.*
import com.example.supermarketapp.db.*
import com.example.supermarketapp.adapter.*
import com.example.supermarketapp.viewmodel.*
import java.util.Date
import com.google.gson.Gson
import androidx.viewpager2.widget.ViewPager2
import com.example.supermarketapp.MenuActivity
import com.example.supermarketapp.R
import com.example.supermarketapp.SupermarketApplication
import com.example.supermarketapp.adapter.ViewPagerAdapter
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator


class CartActivity : MenuActivity() {
    override val layoutId: Int = R.layout.activity_cart
    override val navigationMenuItemId: Int = R.id.nav_cart

    private lateinit var cartAdapter: CartAdapter

    // Αρχικοποιηση το ViewModel
    private val viewModel: CartViewModel by viewModels {
        CartViewModelFactory((application as SupermarketApplication).database.DAOPurchaseHistory())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val tabLayout: TabLayout = findViewById(R.id.tabLayout)
        val viewPager: ViewPager2 = findViewById(R.id.viewPager)


        // Συνδέουμε τον adapter με το ViewPager
        val adapter = ViewPagerAdapter(this)
        viewPager.adapter = adapter

        // Συγχρονισμός το TabLayout με το ViewPager
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Καλάθι Αγορών"
                1 -> "Ιστορικό"
                else -> null
            }
        }.attach()

        updateLanguageIcon()
    }

    private fun updateLanguageIcon() {
        val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
        val currentLang = prefs.getString("language", "el") ?: "el"

        val bottomNavView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        val languageMenuItem = bottomNavView.menu.findItem(R.id.nav_language)

        if (currentLang == "en") {
            languageMenuItem.setIcon(R.drawable.ic_lang_en) // Χρειάζεσαι το vector asset ic_lang_en.xml
        } else {
            languageMenuItem.setIcon(R.drawable.ic_lang_el)
        }
    }
}