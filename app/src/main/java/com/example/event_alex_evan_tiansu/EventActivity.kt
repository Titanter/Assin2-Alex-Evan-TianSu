package com.example.event_alex_evan_tiansu

import android.content.Context
import android.content.SharedPreferences
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.text.method.LinkMovementMethod
import android.util.Log
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.database.*
import com.squareup.picasso.Picasso

@IgnoreExtraProperties
data class Event(
    var category: String = "",
    var date: String = "",
    var imageUrl: String = "",
    var longDesc: String = "",
    var title: String = ""
)

class EventActivity : AppCompatActivity()  {

    private lateinit var database: DatabaseReference
    private lateinit var eventTitle: TextView
    private lateinit var eventImage : ImageView
    private lateinit var eventDesc : TextView
    private lateinit var sharedPref: SharedPreferences
    private var isFavorited = false;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_event)

        eventImage = findViewById(R.id.eventImage)
        eventTitle = findViewById(R.id.eventTitle)
        eventDesc = findViewById(R.id.longDescription)

        val picasso = Picasso.get()

        //making links in description clickable
        eventDesc.movementMethod = LinkMovementMethod.getInstance()

        val eventKey = intent.extras!!.getString("eventKey")

        val image = intent.extras!!.getString("imageUrl")
        val longDesc =intent.extras!!.getString("longDesc")
        val title = intent.extras!!.getString("title")
        val date = intent.extras!!.getString("eventDate")


        eventTitle.text = "$title On $date"
        eventDesc.text = longDesc
        picasso.load(image).into(eventImage)


        //database = FirebaseDatabase.getInstance().getReference().child("events").child(eventKey!!)
        //database.addValueEventListener(eventListener)

        //val dateClicked = intent.extras!!.getString("EventDate")
        //title = dateClicked
        //Toast.makeText(this,dateClicked, Toast.LENGTH_SHORT).show()

        sharedPref = getPreferences(Context.MODE_PRIVATE)
        isFavorited = sharedPref.getBoolean(eventKey + "Favorited", false)

        val fab = findViewById<FloatingActionButton>(R.id.floatingActionButton)

        if (isFavorited) {
            fab.backgroundTintList = ( ColorStateList.valueOf(Color.rgb(240, 24, 146)))
        }
        else {
            fab.backgroundTintList = ( ColorStateList.valueOf(Color.rgb(255, 255, 255)))
        }


        fab.setOnClickListener{
            favoriteOnClick(eventKey!!, fab)
        }


    }

    private fun favoriteOnClick( eventKey: String, fab : FloatingActionButton){

        //If the event is already favorite it will unfavorite and ice versa
        with(sharedPref.edit()){
            putBoolean(eventKey + "Favorited", !isFavorited)
            commit()
        }


        if (isFavorited){

            fab.backgroundTintList = ColorStateList.valueOf(Color.rgb(255, 255, 255))
            Toast.makeText(this, "Unfavorited!", Toast.LENGTH_SHORT).show()
        }
        else{


            fab.backgroundTintList = ColorStateList.valueOf(Color.rgb(240, 24, 146))
            Toast.makeText(this, "Favorited!", Toast.LENGTH_SHORT).show()
        }

        isFavorited = !isFavorited
    }
/*
    private var eventListener: ValueEventListener = object : ValueEventListener {
        override fun onDataChange(dataSnapshot: DataSnapshot) {
            //Get the one event and display its image and description
            val event = dataSnapshot.getValue(Event::class.java)

            val picasso = Picasso.get()
            picasso.load(event!!.imageUrl).into(eventImage)

            eventTitle.text = event.title
            eventDesc.text = event.longDesc
        }
        override fun onCancelled(databaseError: DatabaseError) {
            Toast.makeText(null,"An Error Occured Try Again Later",Toast.LENGTH_LONG).show()
            Log.w("categoryListener", "loadItem:onCancelled", databaseError.toException())
        }
    }
 */

}