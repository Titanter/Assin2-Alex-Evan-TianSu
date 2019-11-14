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

class EventActivity : AppCompatActivity() {

    private lateinit var fab: FloatingActionButton
    private lateinit var userName: String
    private lateinit var eventKey: String
    private lateinit var usersDB: DatabaseReference
    private lateinit var eventTitle: TextView
    private lateinit var eventImage: ImageView
    private lateinit var eventDesc: TextView
    private var isFavorited = false
    private lateinit var userKey : String

    /**
     * Sets up several UI elements using the data from intent extras. Also retrives the authenticated
     * user from shared preferences
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_event)

        eventImage = findViewById(R.id.eventImage)
        eventTitle = findViewById(R.id.eventTitle)
        eventDesc = findViewById(R.id.longDescription)

        val picasso = Picasso.get()

        //making links in description clickable
        eventDesc.movementMethod = LinkMovementMethod.getInstance()

        eventKey = intent.extras!!.getString("eventKey")!!
        val image = intent.extras!!.getString("imageUrl")
        val longDesc = intent.extras!!.getString("longDesc")
        val title = intent.extras!!.getString("title")
        val date = intent.extras!!.getString("eventDate")

        //userName = intent.extras!!.getString("loggedInUserName")!!

        setTitle(title)

        eventTitle.text = title + "\n" + date
        eventDesc.text = longDesc
        picasso.load(image).into(eventImage)


        val sharedPrefs = this.getSharedPreferences("user_data",Context.MODE_PRIVATE)
        Log.i("/T",sharedPrefs.all.toString())
        userName = sharedPrefs.getString("loggedInUserName", "ERROR")!!

        fab = findViewById<FloatingActionButton>(R.id.floatingActionButton)

        usersDB = FirebaseDatabase.getInstance().getReference().child("/users")
        usersDB.addValueEventListener(userListener)


        Log.i("isFavorited2", isFavorited.toString())



        fab.setOnClickListener {
            favoriteOnClick(eventKey!!, fab)
        }


    }

    /**
     *  If the event is already favorited, it will unfavorite it and ice versa and update the database
     */
    private fun favoriteOnClick(eventKey: String, fab: FloatingActionButton) {


        usersDB.child(userName).child(eventKey + "Faved").setValue(!isFavorited)

        Log.i("favoriteOnClick", "" + !isFavorited)

        if (isFavorited) {

            fab.backgroundTintList = ColorStateList.valueOf(Color.rgb(255, 255, 255))
            Toast.makeText(this, "Unfavorited!", Toast.LENGTH_SHORT).show()
        } else {


            fab.backgroundTintList = ColorStateList.valueOf(Color.rgb(240, 24, 146))
            Toast.makeText(this, "Favorited!", Toast.LENGTH_SHORT).show()
        }

        isFavorited = !isFavorited
    }

    private var userListener: ValueEventListener = object : ValueEventListener {
        override fun onCancelled(databaseError: DatabaseError) {
            Toast.makeText(null,"An Error Occured Try Again Later",Toast.LENGTH_LONG).show()
            Log.w("userListener", "loadItem:onCancelled", databaseError.toException())            }

        /**
         * Retrieves the authenticated user from the database and checks whether or not the event is favorited.
         * Sets the background color of the FAB appropiately
         */
        override fun onDataChange(dataSnapshot: DataSnapshot){
            Log.i("userListener",dataSnapshot.toString())

            val users = dataSnapshot.children.iterator()


            while(users.hasNext()) {
                var user = users.next()
                val name = user.key

                if (userName == name) {
                    isFavorited = user.child(eventKey + "Faved").value as Boolean
                    Log.i("isFavorited1", isFavorited.toString())

                    if (isFavorited) {
                        fab.backgroundTintList = (ColorStateList.valueOf(Color.rgb(240, 24, 146)))
                    } else {
                        fab.backgroundTintList = (ColorStateList.valueOf(Color.rgb(255, 255, 255)))
                    }
                    break
                }

            }

        }

    }

}