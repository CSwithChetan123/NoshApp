package com.chetanthapa.noshapp.ui.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.chetanthapa.noshapp.data.Dish
import com.chetanthapa.noshapp.databinding.ItemDishCardBinding


class RecommendedDishAdapter(
): ListAdapter<Dish, RecommendedDishAdapter.ViewHolder>(DishDiffCallback()){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
       val binding = ItemDishCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)

    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val dish = getItem(position)
        holder.bind(dish)
    }
    class ViewHolder(
        private val binding: ItemDishCardBinding
    ): RecyclerView.ViewHolder(binding.root) {
        fun bind(dish: Dish) {

            Glide.with(binding.root.context)
                .load(dish.imageUrl)
                .circleCrop()
                .into(binding.ivDishImage)

            binding.tvDishName.text = dish.dishName
            binding.tvTime.text = "⏱ ${dish.time}min"
            binding.tvRating.text = "4.0"
            binding.ivVegIndicator.setBackgroundColor(if(dish.isVeg) Color.GREEN else Color.RED)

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