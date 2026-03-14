package com.example.reciepeapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.request.RequestOptions
import com.example.reciepeapp.R
import com.example.reciepeapp.entities.Recipes

class MainCategoryAdapter : RecyclerView.Adapter<MainCategoryAdapter.RecyclerViewHolder>() {

    var arrMainCategory = ArrayList<Recipes>()
    var onItemClick: ((Recipes) -> Unit)? = null

    fun setData(arrData: List<Recipes>) {
        arrMainCategory = ArrayList(arrData)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_rv_main_category, parent, false)
        return RecyclerViewHolder(view)
    }

    override fun getItemCount(): Int = arrMainCategory.size

    override fun onBindViewHolder(holder: RecyclerViewHolder, position: Int) {
        val item = arrMainCategory[position]
        holder.dishNameText.text = item.dishName
        holder.itemView.setOnClickListener { onItemClick?.invoke(item) }

        val options = RequestOptions()
            .transform(CenterCrop(), RoundedCorners(holder.itemView.context.resources.getDimensionPixelSize(R.dimen._10sdp)))
            .placeholder(R.drawable.img_dish)
            .error(R.drawable.img_dish)

        if (item.dishImage.isNotBlank()) {
            Glide.with(holder.itemView.context)
                .load(item.dishImage)
                .apply(options)
                .into(holder.imgDish)
        } else {
            Glide.with(holder.itemView.context)
                .load(R.drawable.img_dish)
                .into(holder.imgDish)
        }
    }

    class RecyclerViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgDish: ImageView = view.findViewById(R.id.img_dish)
        val dishNameText: TextView = view.findViewById(R.id.tv_dish_name)
    }
}
