package com.example.reciepeapp.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.reciepeapp.DAO.RecipeDao
import com.example.reciepeapp.entities.Category
import com.example.reciepeapp.entities.CategoryItems
import com.example.reciepeapp.entities.Recipes
import com.example.reciepeapp.entities.converter.CategoryListConveter
import androidx.room.TypeConverters

@Database(entities = [Recipes::class, CategoryItems::class, Category::class], version = 1, exportSchema = false)
@TypeConverters(CategoryListConveter::class)
abstract class RecipeDatabase : RoomDatabase() {

    companion object {
        private var recipesDatabase: RecipeDatabase? = null

        @Synchronized
        fun getDatabase(context: Context): RecipeDatabase {
            if (recipesDatabase == null) {
                recipesDatabase = Room.databaseBuilder(
                    context,
                    RecipeDatabase::class.java,
                    "recipe.db"
                ).build()
            }
            return recipesDatabase!!
        }
    }

    abstract fun recipeDao(): RecipeDao
}