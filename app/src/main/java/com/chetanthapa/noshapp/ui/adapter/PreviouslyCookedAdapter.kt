package com.chetanthapa.noshapp.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.chetanthapa.noshapp.data.PreviouslyCooked
import com.chetanthapa.noshapp.databinding.ItemPreviouslyCookedBinding

class PreviouslyCookedAdapter(
): ListAdapter<PreviouslyCooked, PreviouslyCookedAdapter.PreviouslyCookedViewHolder>(DishDiffCallback()) {


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PreviouslyCookedViewHolder {
        val binding = ItemPreviouslyCookedBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PreviouslyCookedViewHolder(binding)

    }

    override fun onBindViewHolder(
        holder: PreviouslyCookedViewHolder,
        position: Int
    ) {
        val previouslyCooked = getItem(position)
        holder.bind(previouslyCooked)

    }

    class PreviouslyCookedViewHolder(private val binding: ItemPreviouslyCookedBinding): RecyclerView.ViewHolder(binding.root) {
        fun bind(previouslyCooked: PreviouslyCooked) {
            binding.ivPrevDishImage.setImageResource(previouslyCooked.imageRes)
            binding.tvPrevDishName.text = previouslyCooked.name
            binding.tvTimeAgo.text = previouslyCooked.timeAgo

            if(previouslyCooked.rating == null){
                binding.tvRateThis.visibility = View.VISIBLE
                binding.layoutRated.visibility = View.GONE
            }
            else{
                binding.tvRateThis.visibility = View.GONE
                binding.layoutRated.visibility = View.VISIBLE
                binding.tvPrevRating.text = previouslyCooked.rating

            }
        }

    }

    class DishDiffCallback: DiffUtil.ItemCallback<PreviouslyCooked>(){
        override fun areItemsTheSame(
            oldItem: PreviouslyCooked,
            newItem: PreviouslyCooked
        ): Boolean {

            return oldItem.name == newItem.name

        }

        override fun areContentsTheSame(
            oldItem: PreviouslyCooked,
            newItem: PreviouslyCooked
        ): Boolean {

            return oldItem == newItem

        }

    }
}