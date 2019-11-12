package com.example.event_alex_evan_tiansu

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CategoryEventsActivity : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)
        setTitle(R.string.events)
        val categoryClicked = intent.extras!!.getString("category")
        Toast.makeText(this,categoryClicked,Toast.LENGTH_SHORT).show()

        var mRview = findViewById<RecyclerView>(R.id.categorieEvents)

        var testDate = arrayOf("October 21st","October 31st","November 3rd","December 24th",""+categoryClicked)
        var shortDes =  arrayOf("Event Description","Haloween","Random Day","Christmas","Random date aswell")
        var testEventKeys = arrayOf("nicoBar", "entropy", "concordia", "alcArts", "therapyDay")

        mRview.layoutManager= LinearLayoutManager(this)
        mRview.adapter = CategoryEventsAdapter(testDate,shortDes, testEventKeys)



    }
}