package com.chetanthapa.noshapp.data

class DishRepository {
    suspend fun getDishes(): List<Dish> {
        return RetrofitInstance.dishApiService.getDishes()
    }
}