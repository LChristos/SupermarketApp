package com.example.supermarketapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.supermarketapp.R
import com.example.supermarketapp.db.*
import java.util.Locale

class ProductAdapter(private val currentLanguage: String, private val onItemClicked: (Product) -> Unit, private val onAddToCartClicked: (Product) -> Unit) :
    ListAdapter<Product, ProductAdapter.ProductViewHolder>(ProductDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = getItem(position)
        holder.bind(product, currentLanguage, onItemClicked, onAddToCartClicked)
    }

    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameTextView: TextView = itemView.findViewById(R.id.productNameTextView)
        private val priceTextView: TextView = itemView.findViewById(R.id.productPriceTextView)
        private val imageView: ImageView = itemView.findViewById(R.id.productImageView)
        private val addToCartButton: ImageButton = itemView.findViewById(R.id.addToCartButton)

        private val offerTextView: TextView = itemView.findViewById(R.id.productOfferTextView)

        fun bind(product: Product, language: String, onItemClicked: (Product) -> Unit, onAddToCartClicked: (Product) -> Unit) {

            //ΓΛΩΣΣΑ
            nameTextView.text = if (language == "en") {
                product.name_en
            } else {
                product.name_el // Default τα Ελληνικά
            }

            //τιμή
            val priceInEuros = product.price_per_item / 100.0
            priceTextView.text = String.format(Locale.GERMANY, "%.2f€", priceInEuros)

            // Φόρτωση εικόνας
            val filenameFromDb = product.image_filename

            if (!filenameFromDb.isNullOrEmpty()) {
                val resourceName = filenameFromDb.substringBeforeLast(".")

                val imageResId = itemView.context.resources.getIdentifier(
                    resourceName,
                    "drawable",
                    itemView.context.packageName
                )

                // 5. Ελέγχος για έγκυρο ID
                if (imageResId != 0) {
                    imageView.setImageResource(imageResId)
                } else {
                    // Αν το όνομα υπήρχε αλλά δεν βρήκαμε την εικόνα, βάζουμε το placeholder
                    imageView.setImageResource(R.drawable.product_placeholder)
                }
            } else {
                // Αν το όνομα αρχείου ήταν τελείως κενό από τη βάση, βάζουμε το placeholder
                imageView.setImageResource(R.drawable.product_placeholder)
            }

            val offerInfo = product.offer_info

            // Έλεγχος αν το offer_info ΔΕΝ είναι null, κενό, ή η λέξη "NULL"
            if (!offerInfo.isNullOrEmpty() && !offerInfo.equals("NULL", ignoreCase = true)) {
                offerTextView.text = offerInfo
                offerTextView.visibility = View.VISIBLE // Το εμφανίζουμε
            } else {
                offerTextView.visibility = View.GONE // Το κρύβουμε
            }

            //ΚΛΙΚ ΣΕ ΟΛΟΚΛΗΡΟ ΤΟ ITEM
            itemView.setOnClickListener {
                onItemClicked(product)
            }

            addToCartButton.setOnClickListener {
                onAddToCartClicked(product)
            }
        }
    }
}

class ProductDiffCallback : DiffUtil.ItemCallback<Product>() {
    override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean {
        return oldItem.id == newItem.id
    }
    override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean {
        return oldItem == newItem
    }
}