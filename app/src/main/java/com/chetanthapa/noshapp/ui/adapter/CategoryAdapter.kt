package com.chetanthapa.noshapp.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.chetanthapa.noshapp.databinding.ItemCategoryBinding

class CategoryAdapter(
    private val onItemClick: (Pair<String, String>) -> Unit
): ListAdapter<Pair<String, String>, CategoryAdapter.CategoryViewHolder>(CategoryDiffCallback()) {


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CategoryAdapter.CategoryViewHolder {
        val binding = ItemCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoryViewHolder(binding, onItemClick)

    }

    override fun onBindViewHolder(
        holder: CategoryViewHolder,
        position: Int
    ){
        val category = getItem(position)
        holder.bind(category)

    }

    class CategoryViewHolder(
        private val binding: ItemCategoryBinding,
        private val onItemClick: (Pair<String, String>) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(category: Pair<String, String>) {
            Glide.with(binding.root.context)
                .load(category.second)
                .into(binding.ivCategoryImage)


            binding.tvCategoryName.text = category.first
            binding.root.setOnClickListener {
                onItemClick(category)
            }

        }




    }

    class CategoryDiffCallback: DiffUtil.ItemCallback<Pair<String, String>>(){

        override fun areItemsTheSame(
            oldItem: Pair<String, String>,
            newItem: Pair<String, String>
        ): Boolean {
            return oldItem.first == newItem.first

        }

        override fun areContentsTheSame(
            oldItem: Pair<String, String>,
            newItem: Pair<String, String>
        ): Boolean {
            return oldItem == newItem
        }

    }
}