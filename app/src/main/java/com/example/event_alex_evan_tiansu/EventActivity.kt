package com.example.event_alex_evan_tiansu

import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

private lateinit var database: DatabaseReference
private lateinit var eventImage : ImageView
private lateinit var eventDesc : TextView

class EventActivity : AppCompatActivity()  {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_event)

        eventImage = findViewById(R.id.eventImage)
        eventDesc = findViewById(R.id.longDescription)

        database = FirebaseDatabase.getInstance().getReference()

        val imageId = intent.extras!!.getInt("EventImageId")
        eventImage.setImageResource(imageId)

        val dateClicked = intent.extras!!.getString("EventDate")
        setTitle(dateClicked)
        Toast.makeText(this,dateClicked, Toast.LENGTH_SHORT).show()

        val fab = findViewById<FloatingActionButton>(R.id.floatingActionButton)
        fab.setOnClickListener{
            Toast.makeText(this,"Favorited!",Toast.LENGTH_SHORT).show()
        }
    }



}