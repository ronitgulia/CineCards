package com.example.recyclerview

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerview.models.Movies
import android.view.LayoutInflater

class Adapter(var data: MutableList<Movies>) : RecyclerView.Adapter<ItemView>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemView {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_layout, parent, false)
        
        return ItemView(v)
        
    }
 
    override fun onBindViewHolder(item: ItemView, index: Int) {
        val movies = data[index]
        
        movies.image?.let {
            item.img.setImageResource(it)
        }
        item.name.text = movies.name
        item.year.text = movies.year
    }

    override fun getItemCount(): Int {
        return data.size
    }
}