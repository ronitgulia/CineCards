package com.example.recyclerview

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ItemView : RecyclerView.ViewHolder {

    lateinit var img : ImageView
    lateinit var name : TextView
    lateinit var year : TextView

    constructor(itemview : View): super(itemview) {
        img = itemview.findViewById(R.id.img1)
        name = itemview.findViewById(R.id.name1)
        year = itemview.findViewById(R.id.year1)
        }
}