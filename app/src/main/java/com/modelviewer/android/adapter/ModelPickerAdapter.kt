package com.modelviewer.android.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.modelviewer.android.databinding.ItemModelBinding
import com.modelviewer.android.model.ModelItem

class ModelPickerAdapter(
    private val items: List<ModelItem>,
    private val onClick: (ModelItem) -> Unit
) : RecyclerView.Adapter<ModelPickerAdapter.VH>() {

    inner class VH(
        private val binding: ItemModelBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ModelItem) {

            binding.tvName.text = item.name

            binding.root.setOnClickListener {
                onClick(item)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): VH {

        return VH(
            ItemModelBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(
        holder: VH,
        position: Int
    ) {
        holder.bind(items[position])
    }
}