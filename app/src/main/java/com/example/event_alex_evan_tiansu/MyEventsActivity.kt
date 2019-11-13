package com.example.event_alex_evan_tiansu

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MyEventsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_myevents)
        setTitle(R.string.myevents)
        val categoryClicked = intent.extras!!.getString("category")
        Toast.makeText(this,categoryClicked, Toast.LENGTH_SHORT).show()

        var mRview = findViewById<RecyclerView>(R.id.myEvents)

        var testDate = arrayListOf<String>("event test","event test","event test","event test",""+categoryClicked)
        var shortDes =  arrayListOf<String>("event test","event test","event test","event test","event test")
        var eventKeys =  arrayListOf<String>("event test","event test","event test","event test","event test")

        //replace with database code later

        mRview.layoutManager= LinearLayoutManager(this)
        //This method now takes input a MutableList<EventInfo>
        //mRview.adapter = CategoryEventsAdapter(testDate,shortDes, eventKeys)
    }
}