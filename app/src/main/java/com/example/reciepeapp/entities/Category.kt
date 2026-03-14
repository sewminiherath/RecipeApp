package com.example.reciepeapp.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

@Entity(tableName = "Category")
data class Category(

    @field:PrimaryKey(autoGenerate = true)
    var id: Int,



    @ColumnInfo(name = "category_items")
    @field:Expose
    @field:SerializedName("CategoryItems")
    var categoryItems: List<CategoryItems>? = null
)
