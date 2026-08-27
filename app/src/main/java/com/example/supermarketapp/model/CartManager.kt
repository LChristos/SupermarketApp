package com.example.supermarketapp.model

import com.example.supermarketapp.db.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow


data class CartItem(val product: Product, var quantity: Int = 1)

// Singleton
object CartManager {
    // Ξεκινάει πάντα με μια  κενή λίστα).
    private val _cartStateFlow = MutableStateFlow<List<CartItem>>(emptyList())

    // 2. Εκθέτουμε ένα read-only StateFlow προς τα έξω
    val cartStateFlow = _cartStateFlow.asStateFlow()

    // Συνάρτηση για προσθήκη προϊόντος
    fun addProduct(product: Product) {
        val currentItems = _cartStateFlow.value.toMutableList()
        val existingItem = currentItems.find { it.product.id == product.id }

        if (existingItem != null) {
            existingItem.quantity++
        } else {
            currentItems.add(CartItem(product = product, quantity = 1))
        }

        //Ενημερώνουμε την τιμή του StateFlow
        _cartStateFlow.value = currentItems
    }

    // Συνάρτηση για αφαίρεση προϊόντος
    /*fun removeProduct(cartItem: CartItem) {
        val currentItems = _cartStateFlow.value.toMutableList()
        currentItems.remove(cartItem)
        _cartStateFlow.value = currentItems
    }*/

    //ενημέρωση ποσότητας
    fun updateQuantity(cartItem: CartItem, newQuantity: Int) {
        val currentItems = _cartStateFlow.value.toMutableList()
        val itemToUpdate = currentItems.find { it.product.id == cartItem.product.id } ?: return

        if (newQuantity > 0) {
            itemToUpdate.quantity = newQuantity
        } else {
            currentItems.remove(itemToUpdate)
        }
        _cartStateFlow.value = currentItems
    }

    // άδιασμα από το καλάθι
    fun clearCart() {
        _cartStateFlow.value = emptyList()
    }
}