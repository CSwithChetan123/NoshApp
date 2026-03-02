package com.chetanthapa.noshapp.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.chetanthapa.noshapp.data.Dish
import com.chetanthapa.noshapp.data.DishRepository
import kotlinx.coroutines.launch

class HomeViewModel(private val application: Application) : AndroidViewModel(application) {

    private val repository: DishRepository = DishRepository()

    private val _dishes = MutableLiveData<List<Dish>>()
    val dishes: LiveData<List<Dish>> = _dishes

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    init {
        getDishes()
    }

    private fun getDishes() {
        viewModelScope.launch {
            try {
                val dishes = repository.getDishes()
                _dishes.value = dishes
            } catch (e: Exception) {
                _error.value = e.message

            }

        }

    }


}