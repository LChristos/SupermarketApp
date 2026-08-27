package com.example.supermarketapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.supermarketapp.db.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class ProductDetailViewModel(
    private val productDao: DAOProduct,
    private val nutritionDao: DAONutritionValue,
    private val productId: Int
) : ViewModel() {

    // Κρατάμε το προϊόν ως Flow για να παρακολουθούμε αλλαγές
    val product: Flow<Product?> = productDao.getProductById(productId)

    private val _nutritionValue = MutableStateFlow<NutritionValue?>(null)
    val nutritionValue: StateFlow<NutritionValue?> = _nutritionValue

    init {
        // Μόλις δημιουργηθεί το ViewModel, φέρνουμε τις διατροφικές τιμές
        viewModelScope.launch {
            _nutritionValue.value = nutritionDao.getNutritionValueByProductId(productId)
        }
    }

    fun toggleFavourite() {
        viewModelScope.launch {
            val currentProduct = product.first()
            if (currentProduct != null) {
                val newStatus = if (currentProduct.favourites == "YES") "NO" else "YES"
                productDao.updateFavouriteStatus(productId, newStatus)
            }
        }
    }
}