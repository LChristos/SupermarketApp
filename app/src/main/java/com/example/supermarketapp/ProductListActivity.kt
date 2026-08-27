package com.example.supermarketapp


import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Toast
import android.widget.EditText
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.supermarketapp.adapter.ProductAdapter
import kotlinx.coroutines.launch
import com.example.supermarketapp.db.*
import com.example.supermarketapp.model.*
import com.example.supermarketapp.viewmodel.ProductListViewModel
import com.example.supermarketapp.viewmodel.SortOrder
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProductListActivity : MenuActivity() {
    override val layoutId: Int = R.layout.activity_product_list

    override val navigationMenuItemId: Int by lazy {
        when {
            intent.getBooleanExtra("SHOW_FAVOURITES", false) -> R.id.nav_favourites
            intent.getBooleanExtra("SHOW_OFFERS", false) -> R.id.nav_offers
            else -> R.id.nav_categories
        }
    }

    private val viewModel: ProductListViewModel by viewModels {
        // Αρχικοποιούμε το ViewModelFactory με το DAO από τη βάση μας
        ProductListViewModelFactory((application as SupermarketApplication).database.DAOProduct())
    }
    private lateinit var productAdapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setupRecyclerView()

        handleIntent(intent)
        // Άκουσε για αλλαγές στη λίστα προϊόντων και ενημέρωση του adapter
        lifecycleScope.launch {
            viewModel.products.collect { products ->
                productAdapter.submitList(products)
            }
        }

        setupSearchEditText()

        setupSortSpinner()

        updateLanguageIcon()
    }


    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)

        // Επειδή η Activity μπορεί να ξαναχρησιμοποιηθεί, θέτουμε το νέο intent ως το τρέχον.
        setIntent(intent)

        // Καλούμε τη λογική μας για να ξαναφορτώσει τα δεδομένα
        handleIntent(intent)
    }

    private fun handleIntent(intent: Intent?) {
        if (intent == null) return

        when {
            intent.getBooleanExtra("SHOW_FAVOURITES", false) -> {
                supportActionBar?.title = getString(R.string.menu_favourites)
                viewModel.loadFavouriteProducts() // Καλεί τη νέα συνάρτηση
            }
            intent.getBooleanExtra("SHOW_OFFERS", false) -> {
                supportActionBar?.title = getString(R.string.menu_offer)
                viewModel.loadProductsWithOffers()
            }
            else -> {
                val category = intent.getStringExtra("CATEGORY_NAME")
                val subcategories = intent.getStringArrayListExtra("SUBCATEGORIES")
                if (category != null && subcategories != null) {
                    supportActionBar?.title = category
                    viewModel.loadProductsForCategory(category, subcategories)
                }
            }
        }
    }

    private fun setupRecyclerView() {
        val recyclerView: RecyclerView = findViewById(R.id.productsRecyclerView)
        val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
        val currentLang = prefs.getString("language", "el") ?: "el"
        productAdapter = ProductAdapter(
            currentLanguage = currentLang,
            onItemClicked = { product ->
                //κλικ στο item -> Άνοιγμα Λεπτομερειών
                val detailIntent = Intent(this, ProductDetailActivity::class.java).apply {
                    putExtra("PRODUCT_ID", product.id)
                }
                startActivity(detailIntent)
            },
            onAddToCartClicked = { product ->
                //κλικ στο κουμπί του καλαθιού
                CartManager.addProduct(product)
                val productName = if(currentLang == "en") product.name_en else product.name_el
                Toast.makeText(this, "$productName προστέθηκε!", Toast.LENGTH_SHORT).show()
            }
        )
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = productAdapter
    }

    private fun setupSearchEditText() {
        val searchEditText: EditText = findViewById(R.id.searchEditText)
        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString()
                if (query.isNotEmpty()) {
                    viewModel.searchProducts(query)
                } else {
                    handleIntent(intent)
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun setupSortSpinner() {
        val spinner: Spinner = findViewById(R.id.sortingSpinner)
        ArrayAdapter.createFromResource(
            this,
            R.array.sort_options_array,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinner.adapter = adapter
        }
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val selectedSortOrder = when (position) {
                    1 -> SortOrder.PRICE_ASC
                    2 -> SortOrder.PRICE_DESC
                    3 -> SortOrder.NAME_ASC
                    4 -> SortOrder.NAME_DESC
                    else -> SortOrder.DEFAULT // Η θέση 0
                }

                // Καλούμε το ViewModel για να εφαρμόσει τη νέα ταξινόμηση
                viewModel.setSortOrder(selectedSortOrder)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) { }
        }
    }

    private fun updateLanguageIcon() {
        val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
        val currentLang = prefs.getString("language", "el") ?: "el"

        val bottomNavView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        val languageMenuItem = bottomNavView.menu.findItem(R.id.nav_language)

        if (currentLang == "en") {
            languageMenuItem.setIcon(R.drawable.ic_lang_en)
        } else {
            languageMenuItem.setIcon(R.drawable.ic_lang_el)
        }
    }
}

