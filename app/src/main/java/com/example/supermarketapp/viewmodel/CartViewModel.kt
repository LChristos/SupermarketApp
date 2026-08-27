package com.example.supermarketapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.supermarketapp.db.DAOPurchaseHistory
import com.example.supermarketapp.db.PurchaseHistory
import kotlinx.coroutines.launch

import androidx.lifecycle.ViewModelProvider


class CartViewModel(private val dao: DAOPurchaseHistory) : ViewModel() {

    // Αλλάζουμε το όνομα και τον τύπο της παραμέτρου
    fun savePurchaseToHistory(purchase: PurchaseHistory) {
        viewModelScope.launch {
            dao.insertPurchase(purchase)
        }
    }
}

class CartViewModelFactory(private val dao: DAOPurchaseHistory) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CartViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CartViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}