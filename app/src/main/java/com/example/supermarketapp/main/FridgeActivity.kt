package com.example.supermarketapp.main

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import com.example.supermarketapp.MenuActivity
import com.example.supermarketapp.ProductListActivity
import com.example.supermarketapp.R
import com.google.android.material.bottomnavigation.BottomNavigationView

class FridgeActivity : MenuActivity() {
    override val layoutId: Int
        get() = R.layout.activity_subcategory_fridge

    override val navigationMenuItemId: Int = R.id.nav_categories

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Το Κουμπί για κάθε κατηγορία
        val buttonMilk = findViewById<Button>(R.id.milk)
        val buttonYogurt = findViewById<Button>(R.id.yogurt)
        val buttonCheese = findViewById<Button>(R.id.cheese)
        val buttonMeat = findViewById<Button>(R.id.meat)
        val buttonEgg = findViewById<Button>(R.id.egg)
        val buttonButter = findViewById<Button>(R.id.butter)


        buttonMilk.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Είδη Ψυγείου")
                putStringArrayListExtra("SUBCATEGORIES", arrayListOf("Γάλατα"))
            }
            startActivity(intent)
        }

        buttonYogurt.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Είδη Ψυγείου")
                putStringArrayListExtra("SUBCATEGORIES", arrayListOf("Γιαούρτια & Ροφήματα"))
            }
            startActivity(intent)
        }

        buttonCheese.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Είδη Ψυγείου")
                putStringArrayListExtra("SUBCATEGORIES", arrayListOf("Τυριά"))
            }
            startActivity(intent)
        }

        buttonMeat.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Είδη Ψυγείου")
                putStringArrayListExtra("SUBCATEGORIES", arrayListOf("Αλλαντικά"))
            }
            startActivity(intent)
        }

        buttonEgg.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Είδη Ψυγείου")
                putStringArrayListExtra("SUBCATEGORIES", arrayListOf("Αυγά"))
            }
            startActivity(intent)
        }

        buttonButter.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Είδη Ψυγείου")
                putStringArrayListExtra("SUBCATEGORIES", arrayListOf("Βούτυρα & Μαργαρίνες"))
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