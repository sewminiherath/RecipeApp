package com.example.reciepeapp.interfaces

import com.example.reciepeapp.entities.Category
import retrofit2.Call
import retrofit2.http.GET

interface GetDataService {
    @GET("categories.php")
    fun getCategoryList(): Call<List<Category>>


}