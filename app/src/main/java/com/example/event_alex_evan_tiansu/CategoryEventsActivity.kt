package com.example.event_alex_evan_tiansu

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*
import com.squareup.picasso.Picasso

class CategoryEventsActivity : AppCompatActivity(){

    private lateinit var categoryClicked : String
    private lateinit var database: Query
    private lateinit var dates: ArrayList<String>
    private lateinit var shortDescs: ArrayList<String>
    private lateinit var eventKeys: ArrayList<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)
        setTitle(R.string.events)
        categoryClicked = intent.extras!!.getString("category")!!
        Toast.makeText(this,categoryClicked,Toast.LENGTH_SHORT).show()


        database = FirebaseDatabase.getInstance().getReference().child("events").orderByChild("category").equalTo(categoryClicked)
        database.addValueEventListener(categoryEventsListener)

        var mRview = findViewById<RecyclerView>(R.id.categorieEvents)

        /*
        var testDate = arrayOf("October 21st","October 31st","November 3rd","December 24th",""+categoryClicked)
        var shortDes =  arrayOf("Event Description","Haloween","Random Day","Christmas","Random date aswell")
        var testEventKeys = arrayOf("nicoBar", "entropy", "concordia", "alcArts", "therapyDay")

         */

        mRview.layoutManager= LinearLayoutManager(this)
        mRview.adapter = CategoryEventsAdapter(dates,shortDescs, eventKeys)

    }

    private var categoryEventsListener: ValueEventListener = object : ValueEventListener {
        override fun onDataChange(dataSnapshot: DataSnapshot){
            val categoryEvents = dataSnapshot.children.iterator()

            var event : DataSnapshot

            while(categoryEvents.hasNext()){
                event = categoryEvents.next()
                val date = event.child("date").value as String
                var desc = event.child("longDesc").value as String
                val eventKey = event.key as String

                if (desc.length > 30){
                    desc = desc.substring(0, 30) + "..."
                }

                dates.add(date)
                shortDescs.add(desc)
                eventKeys.add(eventKey)
            }




        }
        override fun onCancelled(databaseError: DatabaseError) {
            Toast.makeText(null,"An Error Occured Try Again Later",Toast.LENGTH_LONG).show()
            Log.w("categoryListener", "loadItem:onCancelled", databaseError.toException())
        }
    }
}