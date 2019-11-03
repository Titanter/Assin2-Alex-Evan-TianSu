package com.example.event_alex_evan_tiansu

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import kotlinx.android.synthetic.main.category_list_item.view.*

class CategoryActivityAdapter (dates :Array <String>, shortDes: Array <String> ): RecyclerView.Adapter<CustomViewHolder>(){
    private var listOfDates : Array<String> = dates
    private var listOfShortDescriptions : Array <String> = shortDes

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CustomViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val cell = layoutInflater.inflate(R.layout.category_list_item,parent,false)
        Log.i("onCreateViewHolder","Cell layout initilized")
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
    }
}