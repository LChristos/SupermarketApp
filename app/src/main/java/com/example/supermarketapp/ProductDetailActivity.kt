package com.example.supermarketapp

import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.supermarketapp.db.Product
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import com.example.supermarketapp.db.NutritionValue
import com.example.supermarketapp.db.ProductDetailViewModelFactory
import com.example.supermarketapp.viewmodel.ProductDetailViewModel

class ProductDetailActivity : MenuActivity() {

    override val layoutId: Int = R.layout.activity_product_detail
    // Δεν ανήκει σε καμία βασική κατηγορία, οπότε βάζουμε ένα ID που δεν υπάρχει στο μενού
    override val navigationMenuItemId: Int = -1

    private val productId: Int by lazy { intent.getIntExtra("PRODUCT_ID", -1) }

    private val viewModel: ProductDetailViewModel by viewModels {
        ProductDetailViewModelFactory(
            (application as SupermarketApplication).database.DAOProduct(),
            (application as SupermarketApplication).database.DAONutritionValue(),
            productId
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (productId == -1) {
            // Δεν λάβαμε σωστό ID, κλείσε την οθόνη
            finish()
            return
        }

        val favouriteButton: ImageButton = findViewById(R.id.favouriteToggleButton)
        favouriteButton.setOnClickListener {
            viewModel.toggleFavourite()
        }

        observeProductDetails()
    }

    private fun observeProductDetails() {
        lifecycleScope.launch {
            viewModel.product.collectLatest { product ->
                product?.let { bindProductData(it) }
            }
        }
        lifecycleScope.launch {
            viewModel.nutritionValue.collect { nutrition ->
                nutrition?.let { bindNutritionData(it) }
            }
        }
    }

    private fun bindProductData(product: Product) {
        val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
        val lang = prefs.getString("language", "el") ?: "el"

        val nameTextView: TextView = findViewById(R.id.detailProductNameTextView)
        val ingredientsTextView: TextView = findViewById(R.id.ingredientsTextView)
        val priceTextView: TextView = findViewById(R.id.detailProductPriceTextView)
        val favouriteButton: ImageButton = findViewById(R.id.favouriteToggleButton)
        val imageView: ImageView = findViewById(R.id.detailProductImageView)

        nameTextView.text = if (lang == "en") product.name_en else product.name_el
        ingredientsTextView.text = if (lang == "en") product.ingredients_en else product.ingredients_el

        priceTextView.text = String.format("%.2f€", product.price_per_item / 100.0)

        // Ενημέρωση του κουμπιού αγαπημένων
        val favIcon = if (product.favourites == "YES") R.drawable.ic_favourite_border else R.drawable.ic_favourites
        favouriteButton.setImageResource(favIcon)

        //εικόνα
        val filenameFromDb = product.image_filename
        if (!filenameFromDb.isNullOrEmpty()) {
            val resourceName = filenameFromDb.substringBeforeLast(".")
            val imageResId = resources.getIdentifier(
                resourceName,
                "drawable",
                packageName
            )

            if (imageResId != 0) {
                imageView.setImageResource(imageResId)
            } else {
                imageView.setImageResource(R.drawable.product_placeholder) // Placeholder αν δεν βρεθεί
            }
        } else {
            imageView.setImageResource(R.drawable.product_placeholder) // Placeholder αν είναι κενό το πεδίο
        }
    }

    private fun bindNutritionData(nutrition: NutritionValue) {
        val nutritionTextView: TextView = findViewById(R.id.nutritionTextView)
        val nutritionDetails = buildString {
            append("Ενέργεια: ${nutrition.energyKcal} kcal\n")
            append("Λιπαρά: ${nutrition.fatGrams} g\n")
            append("  εκ των οποίων κορεσμένα: ${nutrition.saturatedGrams} g\n")
            append("Υδατάνθρακες: ${nutrition.carbsGrams} g\n")
            append("  εκ των οποίων σάκχαρα: ${nutrition.sugarsGrams} g\n")
            append("Εδώδιμες Ίνες: ${nutrition.fiberGrams} g\n")
            append("Πρωτεΐνες: ${nutrition.proteinGrams} g\n")
            append("Αλάτι: ${nutrition.saltGrams} g")
        }
        nutritionTextView.text = nutritionDetails
    }
}