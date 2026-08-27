package com.example.supermarketapp.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.RawQuery
import androidx.sqlite.db.SupportSQLiteQuery
import kotlinx.coroutines.flow.Flow

@Dao
interface DAOProduct {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(products: List<Product>)

    @Query("SELECT * FROM products")
    fun getAllProducts(): Flow<List<Product>>

    @Query("SELECT * FROM products WHERE subcategory_el = :subcategoryName")
    fun getProductsBySubcategory(subcategoryName: String): Flow<List<Product>>

    //Παίρνει προϊόντα με βάση κατηγορία και λίστα υποκατηγοριών
    @Query("SELECT * FROM products WHERE category_el = :category AND subcategory_el IN (:subcategories)")
    fun getProductsByCategoryAndSubcategories(category: String, subcategories: List<String>): Flow<List<Product>>

    //αναζήτηση προιόντος
    @Query("SELECT * FROM products WHERE name_el LIKE '%' || :query || '%' OR name_en LIKE '%' || :query || '%'")
    fun searchProducts(query: String): Flow<List<Product>>

    @Query("SELECT * FROM products WHERE offer_info IS NOT NULL AND offer_info != 'NULL'")
    fun getProductsWithOffers(): Flow<List<Product>>

    @Query("SELECT * FROM products WHERE favourites = 'YES'")
    fun getFavouriteProducts(): Flow<List<Product>>

    @Query("SELECT * FROM products WHERE id = :productId")
    fun getProductById(productId: Int): Flow<Product?>

    @Query("UPDATE products SET favourites = :isFavourite WHERE id = :productId")
    suspend fun updateFavouriteStatus(productId: Int, isFavourite: String)

    @RawQuery(observedEntities = [Product::class])
    fun getProductsSorted(query: SupportSQLiteQuery): Flow<List<Product>>
}