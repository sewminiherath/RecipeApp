package com.example.reciepeapp.entities.converter

import androidx.room.TypeConverter
import com.example.reciepeapp.entities.CategoryItems
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class CategoryListConveter {
    private val gson = Gson()
    private val type = object : TypeToken<List<CategoryItems>>() {}.type

    @TypeConverter
    fun fromCategoryList(list: List<CategoryItems>?): String? {
        if (list == null) return null
        return gson.toJson(list, type)
    }

    @TypeConverter
    fun toCategoryList(json: String?): List<CategoryItems>? {
        if (json == null || json.isBlank()) return null
        return gson.fromJson(json, type)
    }
}
