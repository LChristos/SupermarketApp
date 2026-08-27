package com.example.supermarketapp.main

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import com.example.supermarketapp.MenuActivity
import com.example.supermarketapp.ProductListActivity
import com.example.supermarketapp.R
import com.google.android.material.bottomnavigation.BottomNavigationView

class DrinkActivity : MenuActivity() {
    override val layoutId: Int
        get() = R.layout.activity_subcategory_drink

    override val navigationMenuItemId: Int = R.id.nav_categories

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Το Κουμπί για κάθε κατηγορία
        val buttonWater = findViewById<Button>(R.id.water)
        val buttonSoda = findViewById<Button>(R.id.soda)
        val buttonJuice = findViewById<Button>(R.id.juice)

        buttonWater.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Νερά και Αναψυκτικά")
                putStringArrayListExtra("SUBCATEGORIES", arrayListOf("Νερά"))
            }
            startActivity(intent)
        }

        buttonSoda.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Νερά και Αναψυκτικά")
                val desiredSubcategories = arrayListOf("Ενεργειακά Ποτά", "Αναψυκτικά & Σόδες")
                putStringArrayListExtra("SUBCATEGORIES", desiredSubcategories)
            }
            startActivity(intent)
        }

        buttonJuice.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Νερά και Αναψυκτικά")
                putStringArrayListExtra("SUBCATEGORIES", arrayListOf("Χυμοί"))
            }
            startActivity(intent)
        }

        val toolbar = findViewById<com.google.android.material.appbar.MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        toolbar.setNavigationOnClickListener{
            finish()
        }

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