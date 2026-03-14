package com.example.reciepeapp.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

@Entity(tableName = "CategoryItems")
data class CategoryItems(
    @field:PrimaryKey(autoGenerate = true)
    var id: Int,

    @ColumnInfo(name = "idCategory")
    @field:Expose
    @field:SerializedName("idCategory")
    val idCategory: String,

    @ColumnInfo(name = "strCategory")
    @field:Expose
    @field:SerializedName("strCategory")
    val strCategory: String,

    @ColumnInfo(name = "strCategoryThumb")
    @field:Expose
    @field:SerializedName("strCategoryThumb")
    val strCategoryThumb: String,

    @ColumnInfo(name = "strCategoryDescription")
    @field:Expose
    @field:SerializedName("strCategoryDescription")
    val strCategoryDescription: String
)
