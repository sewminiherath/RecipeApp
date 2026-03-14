package com.example.reciepeapp.DAO

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.OnConflictStrategy
import com.example.reciepeapp.entities.Category
import com.example.reciepeapp.entities.Recipes

@Dao
interface RecipeDao {
    @get:Query("SELECT * FROM Category ORDER BY id DESC")
    val getAllCategory: List<Category>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertCategory(category: Category)

    @Query("DELETE FROM Category")
    suspend fun clearDb()
}