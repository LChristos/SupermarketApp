package com.example.supermarketapp.db

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name_el: String,
    val name_en: String,
    val category_el: String,
    val category_en: String,
    val subcategory_el: String?,
    val subcategory_en: String?,
    val price_per_item: Double,
    val price_per_kg_or_lt: Double?,
    val item_weight_info: String?,
    val image_filename: String?,
    val offer_info: String?,
    val ingredients_el: String?,
    val ingredients_en: String?,
    @ColumnInfo(defaultValue = "In Stock")
    val availability: String?,
    @ColumnInfo(defaultValue = "NO")
    val favourites: String
)