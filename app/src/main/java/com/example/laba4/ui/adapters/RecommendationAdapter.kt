package com.example.laba4.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.laba4.R
import com.example.laba4.data.Recommendation

class RecommendationAdapter(
    private val context: Context,
    private val items: List<Recommendation>,
    private val onItemClick: (Recommendation) -> Unit
) : RecyclerView.Adapter<RecommendationAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recommendation, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(context, items[position], onItemClick)
    }

    override fun getItemCount() = items.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val title: TextView = itemView.findViewById(R.id.tv_title)
        private val description: TextView = itemView.findViewById(R.id.tv_description)
        private val image: ImageView = itemView.findViewById(R.id.iv_icon)

        fun bind(context: Context, item: Recommendation, clickListener: (Recommendation) -> Unit) {
            title.text = context.getString(item.nameResId)
            description.text = context.getString(item.descriptionResId)
            image.setImageResource(item.imageResId)
            itemView.setOnClickListener { clickListener(item) }
        }
    }
}