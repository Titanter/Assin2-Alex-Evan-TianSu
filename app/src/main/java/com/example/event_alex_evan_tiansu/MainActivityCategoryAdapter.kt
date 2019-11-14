package com.example.event_alex_evan_tiansu

import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat.startActivity
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso
import kotlinx.android.synthetic.main.category_list_item.view.*

/**
 * This adapter is to set the RecyclerView of the MainActivity Activity
 */
class MainActivityCategoryAdapter (categories: MutableList<CategoryInfo> ): RecyclerView.Adapter<CustomViewHolder>(){

    private var listOfCategories : MutableList<CategoryInfo> = categories

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CustomViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val cell = layoutInflater.inflate(R.layout.category_list_item,parent,false)
        Log.i("onCreateViewHolder","Cell layout initilized")
        return CustomViewHolder(cell)
    }

    /**
     * This method returns the amount of elements in the list since this is whats used
     * to know to display x amount of cells in the Recycler view
     */
    override fun getItemCount(): Int {
        return listOfCategories.size
    }

    /**
     * This method attaches the specified element to the textview or the
     * image view when creating the cells remembering the positon and
     * getting that element from the array
     */
    override fun onBindViewHolder(holder: CustomViewHolder, position: Int) {
        val categoryInfo = listOfCategories[position]

        val categoryPic = categoryInfo.image
        val picasso = Picasso.get()

        holder.view.categoryName?.text = categoryInfo.category

        picasso.load(categoryPic).into(holder.view.categoryImage)

        holder.view.setOnClickListener{
            //val intent = Intent(Intent(holder.view.context, CategoryEventsActivity::class.java))
            val intent = Intent(Intent(holder.view.context, AuthenticationActivity::class.java))

            intent.putExtra("category",categoryInfo.key)
            startActivity(holder.view.context,intent,null)
        }

        Log.i("onBindViewHolder",
            "Category :${categoryInfo.category} binded to the view and onClick initilized to cell"
        )
    }
}

class CustomViewHolder(val view: View) : RecyclerView.ViewHolder(view){}