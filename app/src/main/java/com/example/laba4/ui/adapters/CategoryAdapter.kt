package com.example.laba4.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.laba4.R
import com.example.laba4.data.Category

class CategoryAdapter(
    private val context: Context,
    private val items: List<Category>,
    private val onItemClick: (Category) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(context, items[position], onItemClick)
    }

    override fun getItemCount() = items.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val name: TextView = itemView.findViewById(R.id.tv_category_name)
        private val icon: ImageView = itemView.findViewById(R.id.iv_category_icon)

        fun bind(context: Context, category: Category, clickListener: (Category) -> Unit) {
            name.text = context.getString(category.nameResId)
            icon.setImageResource(category.iconResId)
            itemView.setOnClickListener { clickListener(category) }
        }
    }
}