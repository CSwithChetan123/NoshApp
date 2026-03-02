package com.chetanthapa.noshapp.data

import com.google.gson.annotations.SerializedName

data class Dish(

    @SerializedName("dishName")
    val dishName: String,

    @SerializedName("dishId")
    val dishId: String,

    @SerializedName("imageUrl")
    val imageUrl: String,

    @SerializedName("isVeg")
    val isVeg: Boolean,

    @SerializedName("isPublished")
    val isPublished: Boolean,

    @SerializedName("Time")
    val time: String,

    @SerializedName("dishCategory")
    val dishCategory: String,

    @SerializedName("IngredientCategory")
    val ingredientCategory: String

)
