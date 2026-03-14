package com.example.reciepeapp.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "Recipes")
data class Recipes(
    @field:PrimaryKey(autoGenerate = true)
    var id: Int,

    @ColumnInfo(name = "dishName")
    var dishName: String,

    @ColumnInfo(name = "dishImage")
    var dishImage: String
) : Serializable
