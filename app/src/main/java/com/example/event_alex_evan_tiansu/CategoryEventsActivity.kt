package com.example.event_alex_evan_tiansu

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*
import com.squareup.picasso.Picasso

class CategoryEventsActivity : AppCompatActivity(){

    private lateinit var categoryClicked : String
    private lateinit var database: Query
    private var eventsList : MutableList<EventInfo> = mutableListOf()
    private lateinit var mRview : RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)
        setTitle(R.string.events)
        val sharedPref = this.getSharedPreferences("user_data", Context.MODE_PRIVATE)

        var usersEmail =intent.extras!!.getString("loggedInUserEmail")!!
        var usersName =intent.extras!!.getString("loggedInUserName")!!



        with(sharedPref.edit()){
            putString("loggedInUserEmail", usersEmail)
            putString("loggedInUserName",usersName)
            commit()
        }
        Log.i("CategoryEventsActivity",sharedPref.getString("loggedInUserEmail","ERROR").toString())

        categoryClicked = intent.extras!!.getString("category")!!

        Log.i("EventsActivity",categoryClicked)

        database = FirebaseDatabase.getInstance().getReference("/events").orderByChild("category")
        database.addValueEventListener(categoryEventsListener)

        mRview = findViewById(R.id.categorieEvents)

        mRview.layoutManager= LinearLayoutManager(this)
        mRview.adapter = CategoryEventsAdapter(eventsList)
    }

    private var categoryEventsListener: ValueEventListener = object : ValueEventListener {
        override fun onDataChange(dataSnapshot: DataSnapshot){
            val categoryEvents = dataSnapshot.children.iterator()
            eventsList.clear()
            while(categoryEvents.hasNext()){
                val event = categoryEvents.next()
                val category = event.child("category").value as String
                if(category.equals(categoryClicked)){
                    val categoryEvent = EventInfo.create()

                    categoryEvent.key = event.key as String
                    categoryEvent.date = event.child("date").value as String
                    categoryEvent.longDesc = event.child("longDesc").value as String
                    categoryEvent.imageUrl = event.child("imageUrl").value as String
                    categoryEvent.title = event.child("title").value as String


                    if (categoryEvent.longDesc.length > 30){
                        categoryEvent.shortenDesc = categoryEvent.longDesc.substring(0, 45) + "..."
                    }

                    eventsList.add(categoryEvent)
                }
            }
            (mRview.adapter as CategoryEventsAdapter).notifyDataSetChanged()
        }

        override fun onCancelled(databaseError: DatabaseError) {
            Toast.makeText(null,"An Error Occured Try Again Later",Toast.LENGTH_LONG).show()
            Log.w("categoryListener", "loadItem:onCancelled", databaseError.toException())
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        super.onCreateOptionsMenu(menu)
        menuInflater.inflate(R.menu.main,menu)
        Log.i("onCreateOptionsMenu","Option Menu created")
        return true
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        super.onOptionsItemSelected(item)
        intent = Intent(Intent(this, MainActivity::class.java))
        when(item.itemId){
            R.id.about -> intent = Intent(Intent(this, AboutActivity::class.java))
            R.id.currentEvents-> intent = Intent(Intent(this, CurrentEventsActivity::class.java))
            R.id.myEvents -> intent = Intent(Intent(this, MyEventsActivity::class.java))
            R.id.source -> intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.dawsoncollege.qc.ca/"))
            R.id.logOut ->  FirebaseAuth.getInstance().signOut()
        }
        Log.d("onOptionsItemSelected","intent "+item.itemId+" starting")
        startActivity(intent)
        return true
    }
}