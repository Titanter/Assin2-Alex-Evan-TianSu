package com.example.event_alex_evan_tiansu

import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class MyEventsActivity : AppCompatActivity() {
    //private lateinit var categoryClicked : String
    private lateinit var database: Query
    private var eventsList : MutableList<EventInfo> = mutableListOf()
    private lateinit var mRview : RecyclerView
    private lateinit var sharedPref: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)
        setTitle(R.string.events)
        //categoryClicked = intent.extras!!.getString("category")!!

        //Log.i("EventsActivity",categoryClicked)

        database = FirebaseDatabase.getInstance().getReference("/events").orderByChild("category")
        database.addValueEventListener(categoryEventsListener)

        mRview = findViewById(R.id.categorieEvents)

        mRview.layoutManager= LinearLayoutManager(this)
        mRview.adapter = CategoryEventsAdapter(eventsList)


    }

    private var categoryEventsListener: ValueEventListener = object : ValueEventListener {
        override fun onDataChange(dataSnapshot: DataSnapshot){
            val categoryEvents = dataSnapshot.children.iterator()
            Log.i("categoryEventsListener",dataSnapshot.toString())
            while(categoryEvents.hasNext()){
                var event = categoryEvents.next()
                val category = event.child("category").value as String
                //if(category.equals(categoryClicked)){
                    val categoryEvent = EventInfo.create()

                    categoryEvent.key = event.key as String
                    categoryEvent.date = event.child("date").value as String
                    categoryEvent.longDesc = event.child("longDesc").value as String
                    categoryEvent.imageUrl = event.child("imageUrl").value as String
                    categoryEvent.title = event.child("title").value as String

                    //We are going to need to have a short description field in the database and show that as a short description

                    /*
                    if (desc.length > 30){
                        desc = desc.substring(0, 30) + "..."
                    }
                    */

                    eventsList.add(categoryEvent)
                //}
            }
            (mRview.adapter as CategoryEventsAdapter).notifyDataSetChanged()
        }

        override fun onCancelled(databaseError: DatabaseError) {
            Toast.makeText(null,"An Error Occured Try Again Later",Toast.LENGTH_LONG).show()
            Log.w("categoryListener", "loadItem:onCancelled", databaseError.toException())
        }
    }
}