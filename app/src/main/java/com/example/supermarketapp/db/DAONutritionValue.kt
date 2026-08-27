package com.example.supermarketapp.db

import androidx.room.Dao
import androidx.room.Query

@Dao
interface DAONutritionValue {
    @Query("SELECT * FROM nutrition_values WHERE productId = :productId")
    suspend fun getNutritionValueByProductId(productId: Int): NutritionValue?
}