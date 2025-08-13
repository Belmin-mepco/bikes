package com.example.bikeresellerapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.bikeresellerapp.databinding.ItemBikeBinding

class BikeListAdapter(
    private val onDeleteClicked: (BikeFirestore) -> Unit,
    private val onEditClicked: (BikeFirestore) -> Unit
) : ListAdapter<BikeFirestore, BikeListAdapter.BikeViewHolder>(DiffCallback) {

    companion object DiffCallback : DiffUtil.ItemCallback<BikeFirestore>() {
        override fun areItemsTheSame(oldItem: BikeFirestore, newItem: BikeFirestore): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: BikeFirestore, newItem: BikeFirestore): Boolean {
            return oldItem == newItem
        }
    }

    inner class BikeViewHolder(private val binding: ItemBikeBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(bike: BikeFirestore) {
            binding.tvBikeNumber.text = bike.bikeNumber.toString()
            binding.tvModel.text = bike.model
            binding.tvYear.text = bike.year.toString()
            binding.tvPrice.text = bike.price.toString()


            binding.btnEdit.setOnClickListener { onEditClicked(bike) }
            binding.btnDelete.setOnClickListener { onDeleteClicked(bike) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BikeViewHolder {
        return BikeViewHolder(
            ItemBikeBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: BikeViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}
