package com.example.supermarketapp.db

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.supermarketapp.viewmodel.ProductDetailViewModel

class ProductDetailViewModelFactory(
    private val productDao: DAOProduct,
    private val nutritionDao: DAONutritionValue,
    private val productId: Int
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProductDetailViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProductDetailViewModel(productDao, nutritionDao, productId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}