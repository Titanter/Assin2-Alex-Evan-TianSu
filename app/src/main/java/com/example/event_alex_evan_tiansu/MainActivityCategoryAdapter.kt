package com.example.event_alex_evan_tiansu

import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat.startActivity
import androidx.recyclerview.widget.RecyclerView
import kotlinx.android.synthetic.main.main_list_item.view.*

/**
 * This adapter is to set the RecyclerView of the MainActivity Activity
 */
class MainActivityCategoryAdapter (categories: MutableList<CategoryInfo>, images: Array <Int> ): RecyclerView.Adapter<CustomViewHolder>(){

    private var listOfCategories : MutableList<CategoryInfo> = categories
    private var categoryPictures : Array <Int> = images

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CustomViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val cell = layoutInflater.inflate(R.layout.main_list_item,parent,false)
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

        val categoryPic = categoryPictures[position]

        holder.view.categoryName?.text = categoryInfo.category

        holder.view.categoryImage?.setImageResource(categoryPic)

        holder.view.setOnClickListener{
            val intent = Intent(Intent(holder.view.context, CategoryActivity::class.java))
            intent.putExtra("category",categoryInfo.category)
            startActivity(holder.view.context,intent,null)

            //Toast.makeText(holder.view.context,category,Toast.LENGTH_SHORT).show()
        }
        Log.i("onBindViewHolder",
            "Category :${categoryInfo.category} binded to the view and onClick initilized to cell"
        )
    }
}

class CustomViewHolder(val view: View) : RecyclerView.ViewHolder(view){}