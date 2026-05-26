package com.example.recyclerview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerview.models.Movies

class MainActivity : AppCompatActivity() {


    var data = mutableListOf<Movies>()

    lateinit var recyclerView : RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        data.add(Movies(R.drawable.avatar,"Avatar","2009"))
        data.add(Movies(R.drawable.inception,"Inception","2010"))
        data.add(Movies(R.drawable.interstellar,"Interstellar","2014"))
        data.add(Movies(R.drawable.bladerunner,"Bladerunner","1982"))
        data.add(Movies(R.drawable.oppenheimer,"Oppenheimer","2023"))
        data.add(Movies(R.drawable.matrix,"Matrix","1999"))
        data.add(Movies(R.drawable.dune,"Dune","2000"))
        data.add(Movies(R.drawable.parasite,"Parasite","2019"))
        data.add(Movies(R.drawable.spiderverse,"Spiderverse","2023"))
        data.add(Movies(R.drawable.thedarkknight,"The Dark Knight","2008"))

        recyclerView = findViewById(R.id.recyclerview)


        recyclerView.layoutManager =  LinearLayoutManager( this)
        recyclerView.adapter = Adapter(data)

    }
}