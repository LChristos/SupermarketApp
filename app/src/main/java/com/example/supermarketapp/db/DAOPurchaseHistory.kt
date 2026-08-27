package com.example.supermarketapp.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DAOPurchaseHistory {
    @Insert
    suspend fun insertPurchase(purchase: PurchaseHistory)

    @Query("SELECT * FROM purchase_history ORDER BY purchaseDate DESC")
    fun getAllPurchases(): Flow<List<PurchaseHistory>>

    @Insert
    suspend fun insertAll(purchases: List<PurchaseHistory>)

}