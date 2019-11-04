package com.example.event_alex_evan_tiansu

import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import kotlinx.android.synthetic.main.category_list_item.view.*

class CategoryActivityAdapter (dates :Array <String>, shortDes: Array <String> ): RecyclerView.Adapter<CustomViewHolder>(){
    private var listOfDates : Array<String> = dates
    private var listOfShortDescriptions : Array <String> = shortDes

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CustomViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val cell = layoutInflater.inflate(R.layout.category_list_item,parent,false)
        Log.i("onCreateViewHolder","Cell layout initilized for the categories")
        return CustomViewHolder(cell)
    }

    override fun getItemCount(): Int {
        return listOfDates.size
    }

    override fun onBindViewHolder(holder: CustomViewHolder, position: Int) {
        var date = listOfDates[position]
        var description = listOfShortDescriptions[position]

        holder.view.date?.text = date
        holder.view.shortDescription?.text = description

        holder.view.setOnClickListener{
            val intent = Intent(Intent(holder.view.context, EventActivity::class.java))
            intent.putExtra("EventDate",date)
            ContextCompat.startActivity(holder.view.context, intent, null)

            //Toast.makeText(holder.view.context,category,Toast.LENGTH_SHORT).show()
        }

        Log.i("onBindViewHolder","Text binded to layout for the categories")
    }
}