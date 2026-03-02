package com.chetanthapa.noshapp.data

import retrofit2.http.GET

interface DishApiService {
    @GET("dev/nosh-assignment")
    suspend fun getDishes(): List<Dish>
}
