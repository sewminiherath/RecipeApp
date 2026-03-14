package com.example.reciepeapp

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.Toast
import com.example.reciepeapp.database.RecipeDatabase
import com.example.reciepeapp.entities.Category
import com.example.reciepeapp.entities.retrofitclient.RetrofitClientInstance
import com.example.reciepeapp.interfaces.GetDataService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

@SuppressLint("CustomSplashScreen")
class SplashActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val btnGetStarted = findViewById<Button>(R.id.btnGetStarted)
        btnGetStarted.setOnClickListener {
            startActivity(Intent(this@SplashActivity, HomeActivity::class.java))
            finish()
        }

        getCategories()
    }

    fun getCategories() {
        val loader = findViewById<ProgressBar>(R.id.loader)
        val service = RetrofitClientInstance.retrofitInstance.create(GetDataService::class.java)
        val call = service.getCategoryList()
        call.enqueue(object : Callback<List<Category>> {
            override fun onFailure(call: Call<List<Category>>, t: Throwable) {
                loader.visibility = View.INVISIBLE
                Toast.makeText(this@SplashActivity, "Something Went Wrong", Toast.LENGTH_SHORT).show()
            }

            override fun onResponse(
                call: Call<List<Category>>,
                response: Response<List<Category>>
            ) {
                loader.visibility = View.INVISIBLE
                insertDataIntRoomDb(response.body())
            }
        })
    }

    fun insertDataIntRoomDb(category: List<Category>?) {
        if (category.isNullOrEmpty()) return
        launch {
            withContext(Dispatchers.IO) {
                val db = RecipeDatabase.getDatabase(this@SplashActivity)
                val dao = db.recipeDao()
                dao.clearDb()
                category.forEach { dao.insertCategory(it) }
            }
            runOnUiThread {
                findViewById<Button>(R.id.btnGetStarted).visibility = View.VISIBLE
            }
        }
    }
}
