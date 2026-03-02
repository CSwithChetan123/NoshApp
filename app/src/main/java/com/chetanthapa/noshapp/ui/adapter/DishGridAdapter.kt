package com.chetanthapa.noshapp.ui.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.chetanthapa.noshapp.data.Dish
import com.chetanthapa.noshapp.databinding.ItemDishGridBinding

class DishGridAdapter(): ListAdapter<Dish, DishGridAdapter.DishViewHolder>(DishDiffCallback()){


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DishViewHolder {
        val binding = ItemDishGridBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DishViewHolder(binding)

    }

    override fun onBindViewHolder(holder: DishViewHolder, position: Int) {
        val dish = getItem(position)
        holder.bind(dish)

    }

    class DishViewHolder(private val binding: ItemDishGridBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(dish: Dish) {
            Glide.with(binding.root.context)
                .load(dish.imageUrl)
                .circleCrop()
                .into(binding.ivGridDishImage)

            binding.tvGridDishName.text = dish.dishName
            binding.tvGridTime.text = "⏱ ${dish.time}min"
            binding.tvGridRating.text = "4.0"
            binding.ivGridVegIndicator.setBackgroundColor(if(dish.isVeg) Color.GREEN else Color.RED)
            binding.tvGridDifficulty.text = "Easy"
            

        }

    }

    class DishDiffCallback: DiffUtil.ItemCallback<Dish>() {
        override fun areItemsTheSame(
            oldItem: Dish,
            newItem: Dish
        ): Boolean {
            return oldItem.dishId == newItem.dishId

        }

        override fun areContentsTheSame(
            oldItem: Dish,
            newItem: Dish
        ): Boolean {
            return oldItem == newItem

        }
    }


}