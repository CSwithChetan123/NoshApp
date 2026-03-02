package com.chetanthapa.noshapp.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    private const val baseUrl = "https://fls8oe8xp7.execute-api.ap-south-1.amazonaws.com/"
    private val retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val dishApiService: DishApiService = retrofit.create(DishApiService::class.java)


}