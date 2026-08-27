package com.example.supermarketapp.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.supermarketapp.db.DAOPurchaseHistory
import com.example.supermarketapp.db.PurchaseHistory
import com.example.supermarketapp.model.CartItem
import com.example.supermarketapp.model.CartManager
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class HistoryViewModel(private val dao: DAOPurchaseHistory) : ViewModel() {

    //το ιστορικό ως Flow από το DAO
    val purchaseHistory: StateFlow<List<PurchaseHistory>> = dao.getAllPurchases()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    //επαναπροσθήκη στο καλάθι
    fun reAddToCart(purchase: PurchaseHistory) {
        val gson = Gson()
        // Ορίζουμε τον τύπο της λίστας που περιμένουμε από το JSON
        val type = object : TypeToken<List<CartItem>>() {}.type
        // Μετατρέπουμε το JSON string πίσω σε μια λίστα από CartItem
        val items: List<CartItem> = gson.fromJson(purchase.itemsJson, type)

        // Προσθέτουμε κάθε προϊόν από την παλιά αγορά στο τωρινό καλάθι
        items.forEach { cartItem ->
            for (i in 1..cartItem.quantity) {
                CartManager.addProduct(cartItem.product)
            }
        }
    }
}

class HistoryViewModelFactory(private val dao: DAOPurchaseHistory) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HistoryViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HistoryViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}