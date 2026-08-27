package com.example.supermarketapp.main

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import com.example.supermarketapp.MenuActivity
import com.example.supermarketapp.ProductListActivity
import com.example.supermarketapp.R
import com.google.android.material.bottomnavigation.BottomNavigationView

class FrozenActivity : MenuActivity() {
    override val layoutId: Int
        get() = R.layout.activity_subcategory_frozen

    override val navigationMenuItemId: Int = R.id.nav_categories

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Το Κουμπί για κάθε κατηγορία
        val buttonGreen = findViewById<Button>(R.id.green)
        val buttonMeat = findViewById<Button>(R.id.meat)
        val buttonFish = findViewById<Button>(R.id.fish)
        val buttonReady = findViewById<Button>(R.id.ready)
        val buttonPizza = findViewById<Button>(R.id.pizza)
        val buttonIcecream = findViewById<Button>(R.id.icecream)


        buttonGreen.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Κατεψυγμένα Τρόφιμα")
                val desiredSubcategories = arrayListOf("Λαχανικά & Μυρωδικά", "Λαχανικά")
                putStringArrayListExtra("SUBCATEGORIES", desiredSubcategories)
            }
            startActivity(intent)
        }

        buttonMeat.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Κατεψυγμένα Τρόφιμα")
                putStringArrayListExtra("SUBCATEGORIES", arrayListOf("Κρέατα"))
            }
            startActivity(intent)
        }

        buttonFish.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Κατεψυγμένα Τρόφιμα")
                val desiredSubcategories = arrayListOf("Θαλασσινά", "Ψάρια")
                putStringArrayListExtra("SUBCATEGORIES", desiredSubcategories)
            }
            startActivity(intent)
        }

        buttonReady.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Κατεψυγμένα Τρόφιμα")
                putStringArrayListExtra("SUBCATEGORIES", arrayListOf("Έτοιμα Φαγητά", "Έτοιμα Φαγητά & Σούπες"))
            }
            startActivity(intent)
        }

        buttonPizza.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Κατεψυγμένα Τρόφιμα")
                val desiredSubcategories = arrayListOf("Ζύμες & Πίτες", "Ζύμες & Είδη Αρτοποιίας", "Πίτσες")
                putStringArrayListExtra("SUBCATEGORIES", desiredSubcategories)
            }
            startActivity(intent)
        }

        buttonIcecream.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Κατεψυγμένα Τρόφιμα")
                putStringArrayListExtra("SUBCATEGORIES", arrayListOf("Παγωτά"))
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