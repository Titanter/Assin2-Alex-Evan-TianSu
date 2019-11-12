package com.example.event_alex_evan_tiansu

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class EventActivity : AppCompatActivity()  {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_event)

        val dateClicked = intent.extras!!.getString("EventDate")
        setTitle(dateClicked)
        Toast.makeText(this,dateClicked, Toast.LENGTH_SHORT).show()

        val fab = findViewById<FloatingActionButton>(R.id.floatingActionButton)
        fab.setOnClickListener{
            Toast.makeText(this,"Favorited!",Toast.LENGTH_SHORT).show()
            //put favorite functions here
        }
    }
}