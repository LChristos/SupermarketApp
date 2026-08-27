package com.example.supermarketapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.supermarketapp.R
import com.example.supermarketapp.model.CartItem
import java.util.Locale

class CartAdapter(
    private val currentLanguage: String,
    private val onQuantityChanged: (CartItem, Int) -> Unit
) : ListAdapter<CartItem, CartAdapter.CartViewHolder>(CartItemDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val cartItem = getItem(position)
        holder.bind(cartItem, currentLanguage, onQuantityChanged)
    }

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameTextView: TextView = itemView.findViewById(R.id.cartProductNameTextView)
        private val priceTextView: TextView = itemView.findViewById(R.id.cartProductPriceTextView)
        private val imageView: ImageView = itemView.findViewById(R.id.cartProductImageView)
        private val quantityTextView: TextView = itemView.findViewById(R.id.quantityTextView)
        private val increaseButton: ImageButton = itemView.findViewById(R.id.increaseQuantityButton)
        private val decreaseButton: ImageButton = itemView.findViewById(R.id.decreaseQuantityButton)

        fun bind(
            cartItem: CartItem,
            language: String,
            onQuantityChanged: (CartItem, Int) -> Unit
        ) {
            val product = cartItem.product

            // Εμφάνιση ονόματος, τιμής, εικόνας
            nameTextView.text = if (language == "en") product.name_en else product.name_el

            // Τιμή
            val totalPrice = (product.price_per_item / 100.0) * cartItem.quantity
            priceTextView.text = String.format(Locale.GERMANY, "%.2f€", totalPrice)

            quantityTextView.text = cartItem.quantity.toString()

            // Φόρτωση εικόνας
            val filenameFromDb = product.image_filename
            if (!filenameFromDb.isNullOrEmpty()) {
                val resourceName = filenameFromDb.substringBeforeLast(".")
                val imageResId = itemView.context.resources.getIdentifier(
                    resourceName, "drawable", itemView.context.packageName
                )
                if (imageResId != 0) {
                    imageView.setImageResource(imageResId)
                } else {
                    imageView.setImageResource(R.drawable.product_placeholder)
                }
            } else {
                imageView.setImageResource(R.drawable.product_placeholder)
            }

            //κουμπιά που ρυθμίζουν την ποσότητα
            increaseButton.setOnClickListener {
                onQuantityChanged(cartItem, cartItem.quantity + 1)
            }
            decreaseButton.setOnClickListener {
                onQuantityChanged(cartItem, cartItem.quantity - 1)
            }
        }
    }
}

class CartItemDiffCallback : DiffUtil.ItemCallback<CartItem>() {
    override fun areItemsTheSame(oldItem: CartItem, newItem: CartItem): Boolean {
        return oldItem.product.id == newItem.product.id
    }

    override fun areContentsTheSame(oldItem: CartItem, newItem: CartItem): Boolean {
        return oldItem == newItem
    }
}