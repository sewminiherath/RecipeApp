package com.example.reciepeapp

import android.content.Intent
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.reciepeapp.adapter.MainCategoryAdapter
import com.example.reciepeapp.adapter.SubCategoryAdapter
import com.example.reciepeapp.database.RecipeDatabase
import com.example.reciepeapp.entities.Recipes
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HomeActivity : BaseActivity() {
    var arrMainCategory = ArrayList<Recipes>()
    var arrSubCategory = ArrayList<Recipes>()
    val mainCategoryAdapter = MainCategoryAdapter()
    val subCategoryAdapter = SubCategoryAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Temporary data so UI shows something immediately
        arrMainCategory.add(Recipes(1, "Beef", ""))
        arrMainCategory.add(Recipes(2, "Chicken", ""))
        arrMainCategory.add(Recipes(3, "Dessert", ""))
        arrMainCategory.add(Recipes(4, "SeaFood", ""))
        mainCategoryAdapter.setData(arrMainCategory)

        arrSubCategory.add(Recipes(1, "Beef and mustard pie", ""))
        arrSubCategory.add(Recipes(2, "Chicken and egg salad", ""))
        arrSubCategory.add(Recipes(3, "Banana Milkshake with hot water", ""))
        arrSubCategory.add(Recipes(4, "Prawns with cucumber salad", ""))
        subCategoryAdapter.setData(arrSubCategory)

        val rvMainCategory = findViewById<RecyclerView>(R.id.rv_main_category)
        rvMainCategory.layoutManager = LinearLayoutManager(applicationContext, LinearLayoutManager.HORIZONTAL, false)
        rvMainCategory.adapter = mainCategoryAdapter

        val rvSubCategory = findViewById<RecyclerView>(R.id.rv_sub_category)
        rvSubCategory.layoutManager = LinearLayoutManager(applicationContext, LinearLayoutManager.HORIZONTAL, false)
        rvSubCategory.adapter = subCategoryAdapter

        mainCategoryAdapter.onItemClick = { recipe -> openDetail(recipe) }
        subCategoryAdapter.onItemClick = { recipe -> openDetail(recipe) }

        getDataFromDb()
    }

    private fun openDetail(recipe: Recipes) {
        startActivity(Intent(this, DetailActivity::class.java).apply {
            putExtra(DetailActivity.EXTRA_RECIPE_ID, recipe.id)
            putExtra(DetailActivity.EXTRA_RECIPE_NAME, recipe.dishName)
            putExtra(DetailActivity.EXTRA_RECIPE_IMAGE, recipe.dishImage)
        })
    }

    private fun getDataFromDb() {
        launch {
            val cat = withContext(Dispatchers.IO) {
                RecipeDatabase.getDatabase(this@HomeActivity).recipeDao().getAllCategory
            }
            arrMainCategory = ArrayList(
                cat.map { c ->
                    val first = c.categoryItems?.firstOrNull()
                    Recipes(c.id, first?.strCategory ?: "Category ${c.id}", first?.strCategoryThumb ?: "")
                }
            )
            if (arrMainCategory.isNotEmpty()) {
                mainCategoryAdapter.setData(arrMainCategory)
            }
        }
    }
}
