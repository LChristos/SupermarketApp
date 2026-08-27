package com.example.supermarketapp.db

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "nutrition_values",
    foreignKeys = [
        ForeignKey(
            entity = Product::class,
            parentColumns = ["id"],
            childColumns = ["productId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class NutritionValue(
    @PrimaryKey(autoGenerate = true)
    val nutritionId: Int = 0,
    val productId: Int,

    val energyKcal: Int?,
    val fatGrams: Double?,
    val saturatedGrams: Double?,
    val carbsGrams: Double?,
    val sugarsGrams: Double?,
    val fiberGrams: Double?,
    val proteinGrams: Double?,
    val saltGrams: Double?
)