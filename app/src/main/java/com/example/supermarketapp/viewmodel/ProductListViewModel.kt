package com.example.supermarketapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.supermarketapp.db.DAOProduct
import com.example.supermarketapp.db.Product
import kotlinx.coroutines.flow.*


enum class SortOrder {
    DEFAULT,
    PRICE_ASC,
    PRICE_DESC,
    NAME_ASC,
    NAME_DESC
}

//για να ορίσουμε τα δεδομένα
sealed class ProductQuery {
    data class Category(val categoryName: String, val subcategories: List<String>) : ProductQuery()
    data class Search(val query: String) : ProductQuery()
    object Offers : ProductQuery()
    object Favourites : ProductQuery()
}

class ProductListViewModel(private val dao: DAOProduct) : ViewModel() {


    private val _query = MutableStateFlow<ProductQuery?>(null)
    // Η τρέχουσα ταξινόμηση
    private val _sortOrder = MutableStateFlow(SortOrder.DEFAULT)


    //  επιστρέφει την ενημερωμένη, ταξινομημένη λίστα.
    val products: StateFlow<List<Product>> = combine(
        _query,
        _sortOrder
    ) { query, sortOrder ->
        // Παίρνουμε την αρχική λίστα ανάλογα με το query
        val initialList = when (query) {
            is ProductQuery.Category -> dao.getProductsByCategoryAndSubcategories(query.categoryName, query.subcategories)
            is ProductQuery.Search -> dao.searchProducts(query.query)
            is ProductQuery.Offers -> dao.getProductsWithOffers()
            is ProductQuery.Favourites -> dao.getFavouriteProducts()
            null -> emptyFlow()
        }.first() // παίρνει το τελευταίο αποτέλεσμα της Flow

        // Ταξινομούμε την παραπάνω λίστα στη μνήμη
        when (sortOrder) {
            SortOrder.PRICE_ASC -> initialList.sortedBy { it.price_per_item }
            SortOrder.PRICE_DESC -> initialList.sortedByDescending { it.price_per_item }
            SortOrder.NAME_ASC -> initialList.sortedBy { if (it.name_el.isNotEmpty()) it.name_el else it.name_en }
            SortOrder.NAME_DESC -> initialList.sortedByDescending { if (it.name_el.isNotEmpty()) it.name_el else it.name_en }
            SortOrder.DEFAULT -> initialList
        }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())



    //συναρτήσεις για να αλλάξει η κατάσταση.

    fun loadProductsForCategory(category: String, subcategories: List<String>) {
        _query.value = ProductQuery.Category(category, subcategories)
    }

    fun loadProductsWithOffers() {
        _query.value = ProductQuery.Offers
    }

    fun loadFavouriteProducts() {
        _query.value = ProductQuery.Favourites
    }

    fun searchProducts(query: String) {
        if (query.length < 2) { // θα βάλουμε ένα όριο για να μην ψάχνει συνέχεια
            //ξαναφόρτωσε το προηγούμενο state
            return
        }
        _query.value = ProductQuery.Search(query)
    }

    fun setSortOrder(sortOrder: SortOrder) {
        _sortOrder.value = sortOrder
    }
}