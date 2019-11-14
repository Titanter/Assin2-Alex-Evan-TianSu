package com.example.event_alex_evan_tiansu

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class CurrentEventsActivity  : AppCompatActivity(){
    private lateinit var database: Query
    private var eventsList : MutableList<EventInfo> = mutableListOf()
    private lateinit var mRview : RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)
        setTitle(R.string.current)

        database = FirebaseDatabase.getInstance().getReference("/events").orderByChild("category")
        database.addValueEventListener(currentEventsListener)

        mRview = findViewById(R.id.currentEvents)

        mRview.layoutManager= LinearLayoutManager(this)
        mRview.adapter = CategoryEventsAdapter(eventsList)
    }

    private var currentEventsListener: ValueEventListener = object : ValueEventListener {
        override fun onDataChange(dataSnapshot: DataSnapshot){
            val currentEvents = dataSnapshot.children.iterator()
            Log.i("currentEventsListener",dataSnapshot.toString())
            while(currentEvents.hasNext()){
                var event = currentEvents.next()
                val category = event.child("category").value as String
                val currentEvent = EventInfo.create()

                currentEvent.key = event.key as String
                currentEvent.date = event.child("date").value as String
                currentEvent.longDesc = event.child("longDesc").value as String
                currentEvent.imageUrl = event.child("imageUrl").value as String
                currentEvent.title = event.child("title").value as String

                    //We are going to need to have a short description field in the database and show that as a short description

                    /*
                    if (desc.length > 30){
                        desc = desc.substring(0, 30) + "..."
                    }
                    */

                    eventsList.add(currentEvent)
            }
            (mRview.adapter as CategoryEventsAdapter).notifyDataSetChanged()
        }

        override fun onCancelled(databaseError: DatabaseError) {
            Toast.makeText(null,"An Error Occured Try Again Later",Toast.LENGTH_LONG).show()
            Log.w("currentListener", "loadItem:onCancelled", databaseError.toException())
        }
    }
}