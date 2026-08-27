package com.example.supermarketapp.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(entities = [Product::class, NutritionValue::class, PurchaseHistory::class], version = 1, exportSchema = false)
@TypeConverters(Convert::class)
abstract class SupermarketDatabase : RoomDatabase() {

    abstract fun DAOProduct(): DAOProduct
    abstract fun DAONutritionValue(): DAONutritionValue
    abstract fun DAOPurchaseHistory(): DAOPurchaseHistory

    // 3.Object για τη δημιουργία και φόρτωση της βάσης
    companion object {
        @Volatile
        private var INSTANCE: SupermarketDatabase? = null

        private const val DATABASE_NAME = "Supermarket.db"

        fun getDatabase(context: Context): SupermarketDatabase {
            // Επιστρέφει την  instance ή φτιάχνει καινούρια αν δεν υπάρχει
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SupermarketDatabase::class.java,
                    DATABASE_NAME
                )

                    .createFromAsset(DATABASE_NAME)
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}