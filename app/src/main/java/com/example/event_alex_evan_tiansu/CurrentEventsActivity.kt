package com.example.event_alex_evan_tiansu

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CurrentEventsActivity  : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_current)
        setTitle(R.string.current)
        val categoryClicked = intent.extras!!.getString("category")
        Toast.makeText(this,categoryClicked, Toast.LENGTH_SHORT).show()

        var mRview = findViewById<RecyclerView>(R.id.currentEvents)

        var testDate = arrayListOf<String>("current test","current test","current test","current test",""+categoryClicked)
        var shortDes =  arrayListOf<String>("current test","current test","current test","current test","current test")
        var eventKeys =  arrayListOf<String>("current test","current test","current test","current test","current test")


        //replace with database code later

        mRview.layoutManager= LinearLayoutManager(this)
        //This method now takes input a MutableList<EventInfo>
        //mRview.adapter = CategoryEventsAdapter(testDate,shortDes, eventKeys)
    }
}