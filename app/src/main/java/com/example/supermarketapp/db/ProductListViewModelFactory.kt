package com.example.supermarketapp.db

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.supermarketapp.viewmodel.ProductListViewModel

class ProductListViewModelFactory(private val dao: DAOProduct) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProductListViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProductListViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}