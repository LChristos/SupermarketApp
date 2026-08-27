package com.example.supermarketapp.main

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import com.example.supermarketapp.MenuActivity
import com.example.supermarketapp.ProductListActivity
import com.example.supermarketapp.R
import com.google.android.material.bottomnavigation.BottomNavigationView

class CategoryActivity : MenuActivity() {
    override val layoutId: Int
        get() = R.layout.activity_categories

    override val navigationMenuItemId: Int = R.id.nav_categories

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Το Κουμπί για κάθε κατηγορία
        val buttonFruit = findViewById<Button>(R.id.fruit)
        val buttonVegetable = findViewById<Button>(R.id.vegetable)
        val buttonMeat = findViewById<Button>(R.id.meat)
        val buttonFish = findViewById<Button>(R.id.fish)
        val buttonFrozen = findViewById<Button>(R.id.frozen)
        val buttonRefrigerated = findViewById<Button>(R.id.fridge)
        val buttonSnack = findViewById<Button>(R.id.snack)
        val buttonDrink = findViewById<Button>(R.id.drink)

        buttonFruit.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Φρούτα & Λαχανικά")
                putStringArrayListExtra("SUBCATEGORIES", arrayListOf("Φρούτα"))
            }
            startActivity(intent)
        }

        buttonVegetable.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Φρούτα & Λαχανικά")
                putStringArrayListExtra("SUBCATEGORIES", arrayListOf("Λαχανικά"))
            }
            startActivity(intent)
        }

        buttonMeat.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Φρέσκο Κρέας & Ψάρια")
                putStringArrayListExtra("SUBCATEGORIES", arrayListOf("Χοιρινό", "Μοσχάρι", "Κοτόπουλο"))
            }
            startActivity(intent)
        }

        buttonFish.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Φρέσκο Κρέας & Ψάρια")
                putStringArrayListExtra("SUBCATEGORIES", arrayListOf("Ψάρια"))
            }
            startActivity(intent)
        }

        buttonFrozen.setOnClickListener {
            val intent = Intent(this, FrozenActivity::class.java)
            startActivity(intent)
        }

        buttonRefrigerated.setOnClickListener {
            val intent = Intent(this, FridgeActivity::class.java)
            startActivity(intent)
        }

        buttonSnack.setOnClickListener {
            val intent = Intent(this, SnackActivity::class.java)
            startActivity(intent)
        }

        buttonDrink.setOnClickListener {
            val intent = Intent(this, DrinkActivity::class.java)
            startActivity(intent)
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