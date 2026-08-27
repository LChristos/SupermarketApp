package com.example.supermarketapp.db

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "purchase_history")
data class PurchaseHistory(
    @PrimaryKey(autoGenerate = true)
    val id: Long? = null,

    val purchaseDate: Date,
    val itemsJson: String,
    val totalPrice: Double
)