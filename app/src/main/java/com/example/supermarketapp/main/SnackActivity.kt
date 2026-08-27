package com.example.supermarketapp.main

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import com.example.supermarketapp.MenuActivity
import com.example.supermarketapp.ProductListActivity
import com.example.supermarketapp.R
import com.google.android.material.bottomnavigation.BottomNavigationView

class SnackActivity : MenuActivity() {
    override val layoutId: Int
        get() = R.layout.activity_subcatergory_snack

    override val navigationMenuItemId: Int = R.id.nav_categories

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Το Κουμπί για κάθε κατηγορία
        val buttonNut = findViewById<Button>(R.id.nut)
        val buttonChip = findViewById<Button>(R.id.chip)
        val buttonChocolate = findViewById<Button>(R.id.chocolate)
        val buttonBiscuit = findViewById<Button>(R.id.biscuit)

        buttonNut.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Σνακς και Ξηροί Καρποί")
                putStringArrayListExtra("SUBCATEGORIES", arrayListOf("Ξηροί Καρποί"))
            }
            startActivity(intent)
        }

        buttonChip.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Σνακς και Ξηροί Καρποί")
                putStringArrayListExtra("SUBCATEGORIES", arrayListOf("Πατατάκια, Ποπ Κορν , Γαριδάκια"))
            }
            startActivity(intent)
        }

        buttonChocolate.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Σνακς και Ξηροί Καρποί")
                val desiredSubcategories = arrayListOf("Σοκολάτες", "Σοκολάτες & Γκοφρέτες")
                putStringArrayListExtra("SUBCATEGORIES", desiredSubcategories)
            }
            startActivity(intent)
        }

        buttonBiscuit.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java).apply {
                putExtra("CATEGORY_NAME", "Σνακς και Ξηροί Καρποί")
                val desiredSubcategories = arrayListOf("Μπισκότα", "Μπισκότα & Γκοφρέτες")
                putStringArrayListExtra("SUBCATEGORIES", desiredSubcategories)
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