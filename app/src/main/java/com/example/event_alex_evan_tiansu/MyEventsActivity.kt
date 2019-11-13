package com.example.event_alex_evan_tiansu

import android.content.Context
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
    private lateinit var eventsDB: Query
    private lateinit var usersDB : Query
    private var eventsList : MutableList<EventInfo> = mutableListOf()
    private var myEventsList : MutableList<EventInfo> = mutableListOf()
    private lateinit var mRview : RecyclerView
    private lateinit var sharedPrefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)
        setTitle(R.string.myevents)

        eventsDB = FirebaseDatabase.getInstance().getReference("/events")
        eventsDB.addValueEventListener(eventsListener)

        sharedPrefs = getPreferences(Context.MODE_PRIVATE)

        usersDB = FirebaseDatabase.getInstance().getReference("/users")


        mRview = findViewById(R.id.myEvents)

        mRview.layoutManager= LinearLayoutManager(this)
        mRview.adapter = CategoryEventsAdapter(myEventsList)


    }

    private var eventsListener: ValueEventListener = object : ValueEventListener {
        override fun onCancelled(databaseError: DatabaseError) {
            Toast.makeText(null,"An Error Occured Try Again Later",Toast.LENGTH_LONG).show()
            Log.w("eventsListener", "loadItem:onCancelled", databaseError.toException())
        }

        override fun onDataChange(dataSnapshot: DataSnapshot){
            val events = dataSnapshot.children.iterator()
            Log.i("eventsListener",dataSnapshot.toString())
            while(events.hasNext()){
                var event = events.next()

                val eventInfo = EventInfo.create()

                eventInfo.key = event.key as String
                eventInfo.date = event.child("date").value as String
                eventInfo.longDesc = event.child("longDesc").value as String
                eventInfo.imageUrl = event.child("imageUrl").value as String
                eventInfo.title = event.child("title").value as String

                eventsList.add(eventInfo)

            }
            (mRview.adapter as CategoryEventsAdapter).notifyDataSetChanged()
        }

        private var usersListener: ValueEventListener = object : ValueEventListener {
            override fun onCancelled(databaseError: DatabaseError) {
                Toast.makeText(null,"An Error Occured Try Again Later",Toast.LENGTH_LONG).show()
                Log.w("usersListener", "loadItem:onCancelled", databaseError.toException())            }

            override fun onDataChange(dataSnapshot: DataSnapshot){
                Log.i("usersListener",dataSnapshot.toString())

                val users = dataSnapshot.children.iterator()
                val email = sharedPrefs.getString("loggedInUserEmail", "ERROR")

                while(users.hasNext()) {
                    var user = users.next()
                    val userEmail = user.child("email").value as String

                    if (userEmail == email) {
                        for (event in eventsList) {
                            if (user.child(event.key + "Faved").value as Boolean){
                                myEventsList.add(event)
                            }
                        }
                        break
                    }



                }

            }

        }


    }
}
