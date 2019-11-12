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
import com.google.firebase.database.*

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

        val dateClicked = intent.extras!!.getString("EventDate")
        setTitle(dateClicked)
        Toast.makeText(this,dateClicked, Toast.LENGTH_SHORT).show()

        val fab = findViewById<FloatingActionButton>(R.id.floatingActionButton)
        fab.setOnClickListener{
            favoriteOnClick()//add database ref,others?
            //also create array of faves
            //Toast.makeText(this,"Favorited!",Toast.LENGTH_SHORT).show()
        }
    }

    fun favoriteOnClick(){

    }

    /**
     * This variable is an event listener on the database, so if
     * the database is changed this will be called also this is called
     * on start of the application
     *
     * ** Change for Event activity **
     */
    private var categoryListener: ValueEventListener = object : ValueEventListener {
        override fun onDataChange(dataSnapshot: DataSnapshot) {
            //loadCategoryList(dataSnapshot)
        }
        override fun onCancelled(databaseError: DatabaseError) {
            Toast.makeText(null,"An Error Occured Try Again Later",Toast.LENGTH_LONG).show()
            Log.w("categoryListener", "loadItem:onCancelled", databaseError.toException())
        }
    }

}