package com.chetanthapa.noshapp

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.chetanthapa.noshapp.data.Dish
import com.chetanthapa.noshapp.data.PreviouslyCooked
import com.chetanthapa.noshapp.databinding.ActivityMainBinding
import com.chetanthapa.noshapp.ui.adapter.CategoryAdapter
import com.chetanthapa.noshapp.ui.adapter.DishGridAdapter
import com.chetanthapa.noshapp.ui.adapter.PreviouslyCookedAdapter
import com.chetanthapa.noshapp.ui.adapter.RecommendedDishAdapter
import com.chetanthapa.noshapp.ui.home.HomeViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var allDishes = listOf<Dish>()
    private var dishCategory = listOf<Pair<String, String>>()
    private var ingredientCategory = listOf<Pair<String, String>>()
    private val homeViewModel: HomeViewModel by viewModels()
    private var isDishTabSelected = false
    private var isIngredientTabSelected = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setUpRecyclerView()
        setUpObserver()
        setUpPreviouslyCookedView()
        setUpClickListener()
        setUpSearch()
    }

    private fun setUpRecyclerView() {
        binding.rvRecommended.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvRecommended.adapter = RecommendedDishAdapter()

        binding.rvPreviouslyCooked.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvPreviouslyCooked.adapter = PreviouslyCookedAdapter()

        binding.rvDishGrid.layoutManager = GridLayoutManager(this, 2)
        binding.rvDishGrid.adapter = DishGridAdapter()

        binding.rvCategories.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvCategories.adapter = CategoryAdapter(
            onItemClick = { clickedCategory ->
                if (isDishTabSelected) {
                    val filteredDish = allDishes.filter { it.dishCategory == clickedCategory.first}
                    (binding.rvDishGrid.adapter as DishGridAdapter).submitList(filteredDish)
                } else {
                    val filteredDish = allDishes.filter { it.ingredientCategory == clickedCategory.first}
                    (binding.rvDishGrid.adapter as DishGridAdapter).submitList(filteredDish)
                }
            }

        )
    }

    private fun setUpObserver(){
        homeViewModel.dishes.observe(this){dish ->
            val publishDish = dish.filter { it.isPublished }
            allDishes = publishDish
            (binding.rvRecommended.adapter as RecommendedDishAdapter).submitList(allDishes)

            dishCategory = publishDish.distinctBy { it.dishCategory}.map { Pair(it.dishCategory, it.imageUrl) }
            ingredientCategory = publishDish.distinctBy { it.ingredientCategory}.map { Pair(it.ingredientCategory, it.imageUrl) }

            (binding.rvCategories.adapter as CategoryAdapter).submitList(ingredientCategory)

            // val filteredDish = publishDish.filter { it.dishCategory == dishCategory.first().first}
            (binding.rvDishGrid.adapter as DishGridAdapter).submitList(allDishes)


        }

    }

    private fun setUpClickListener(){
        binding.tabDish.setOnClickListener {
            (binding.rvCategories.adapter as CategoryAdapter).submitList(dishCategory)
            binding.tabDish.setBackgroundResource(R.drawable.bg_tab_selected)
            binding.tabIngredients.setBackgroundResource(R.drawable.bg_tab_unselected)

            isDishTabSelected = true
            isIngredientTabSelected = false
        }

        binding.tabIngredients.setOnClickListener {
            (binding.rvCategories.adapter as CategoryAdapter).submitList(ingredientCategory)
            binding.tabIngredients.setBackgroundResource(R.drawable.bg_tab_selected)
            binding.tabDish.setBackgroundResource(R.drawable.bg_tab_unselected)

            isDishTabSelected = false
            isIngredientTabSelected = true

        }

    }

    private fun setUpPreviouslyCookedView(){
        val previouslyCooked = listOf(
            PreviouslyCooked("Bokchoy Stirr...", "Today • 4:33 pm", R.drawable.bokchoy, "4.5"),
            PreviouslyCooked("Aloo Matar", "Yesterday • 4:33 pm", R.drawable.aloo, "3.8"),
            PreviouslyCooked("Spinach", "Yesterday • 4:33 pm", R.drawable.spinach, "5.0")
        )
        (binding.rvPreviouslyCooked.adapter as PreviouslyCookedAdapter).submitList(previouslyCooked)

    }

    private fun setUpSearch(){

        binding.etSearch.addTextChangedListener{ text ->
            searchFood(text.toString())


        }
    }

    private fun searchFood(text: String) {
        if (text.isEmpty()) {
            (binding.rvDishGrid.adapter as DishGridAdapter).submitList(allDishes)
            return
        }
        val dishName = allDishes.filter { it.dishName.contains(text, ignoreCase = true) }
        val dishCategory = allDishes.filter { it.dishCategory.contains(text, ignoreCase = true) }
        val ingredientCategory = allDishes.filter { it.ingredientCategory.contains(text, ignoreCase = true) }

        val filteredDishes = dishName + dishCategory + ingredientCategory
        (binding.rvDishGrid.adapter as DishGridAdapter).submitList(filteredDishes.distinct())
    }

}