package com.example.event_alex_evan_tiansu

import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import kotlinx.android.synthetic.main.category_event_list_item.view.*

class CategoryEventsAdapter (events: MutableList<EventInfo>): RecyclerView.Adapter<CustomViewHolder>(){


    private var listOfEvents: MutableList<EventInfo> = events

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CustomViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val cell = layoutInflater.inflate(R.layout.category_event_list_item,parent,false)
        Log.i("onCreateViewHolder","Cell layout initilized for the categories")
        return CustomViewHolder(cell)
    }

    override fun getItemCount(): Int {
        return listOfEvents.size
    }

    override fun onBindViewHolder(holder: CustomViewHolder, position: Int) {
        var date = listOfEvents[position].date
        var description =  listOfEvents[position].shortenDesc
        var eventKey =  listOfEvents[position].key

        holder.view.date?.text = date
        holder.view.shortDescription?.text = description

        holder.view.setOnClickListener{
            val intent = Intent(Intent(holder.view.context, EventActivity::class.java))
            intent.putExtra("eventDate",date)
            intent.putExtra("eventKey", eventKey)
            intent.putExtra("longDesc",listOfEvents[position].longDesc)
            intent.putExtra("imageUrl",listOfEvents[position].imageUrl)
            intent.putExtra("title",listOfEvents[position].title)

            ContextCompat.startActivity(holder.view.context, intent, null)
        }

        Log.i("onBindViewHolder","Text binded to layout for the categories")
    }
}