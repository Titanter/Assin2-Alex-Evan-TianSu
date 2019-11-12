package com.example.event_alex_evan_tiansu

import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*


class MainActivity : AppCompatActivity() {

    private lateinit var database: DatabaseReference
    private var categoryList : MutableList<CategoryInfo> = mutableListOf()
    private lateinit var mView : RecyclerView
    private lateinit var mAuth : FirebaseAuth

    /**
     * This variable is an event listiner on the database, so if
     * the database is changed this will be called also this is called
     * on start of the application
     */
    private var categoryListener: ValueEventListener = object : ValueEventListener {
        override fun onDataChange(dataSnapshot: DataSnapshot) {
            loadCategoryList(dataSnapshot)
        }
        override fun onCancelled(databaseError: DatabaseError) {
            Toast.makeText(null,"An Error Occured Try Again Later",Toast.LENGTH_LONG).show()
            Log.w("categoryListener", "loadItem:onCancelled", databaseError.toException())
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //FirebaseDatabase.getInstance().setPersistenceEnabled(true)
        setContentView(R.layout.activity_main)
        setTitle(R.string.categories)
        mView = findViewById(R.id.mainRecyclerView)
        categoryList = mutableListOf()

        mAuth = FirebaseAuth.getInstance()
        //Connection to database
        database = FirebaseDatabase.getInstance().getReference()
        database.orderByKey().addValueEventListener(categoryListener)

        mView.layoutManager = LinearLayoutManager(this)
        mView.adapter = MainActivityCategoryAdapter(categoryList)

        mAuth.addAuthStateListener (mAuthListiner)

        Log.i("Oncreate","On create finished")
    }
    //http://mariechatfield.com/tutorials/firebase/step2.html

    /**
     * This method sets up the option menu refrencing the menu
     * xml file created
     */
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        super.onCreateOptionsMenu(menu)
        menuInflater.inflate(R.menu.main,menu)
        Log.i("onCreateOptionsMenu","Option Menu created")
        return true
    }

    /**
     * This method looks at what item is specifically selected
     * and depending on what is selected it will complete that
     * action, for example, if source is clicked it will start
     * an implicit intent to visit dawsons website
     */
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        super.onOptionsItemSelected(item)
        when(item.itemId){
            R.id.about -> intent = Intent(Intent(this, AboutActivity::class.java))
            R.id.currentEvents-> intent = Intent(Intent(this, CurrentEventsActivity::class.java))
            R.id.myEvents -> intent = Intent(Intent(this, MyEventsAcitivity::class.java))
            R.id.source -> intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.dawsoncollege.qc.ca/"))
            R.id.logOut ->  FirebaseAuth.getInstance().signOut()
        }
        Log.d("onOptionsItemSelected","intent "+item.itemId+" starting")
        startActivity(intent)
        return true
    }

    /**
     * This method talks to the database and retrives
     * data and stores it into a category list which
     * is then passed to the recycler adapter to then
     * display for the user along with the image
     */
    private fun loadCategoryList(dataSnapshot : DataSnapshot){
        Log.i("loadCategoryList","Method Started" )

        val categories = dataSnapshot.children.iterator()

        if(categories.hasNext()){
            categoryList.clear()

            val index = categories.next()
            val iterator = index.children.iterator()

            while (iterator.hasNext()){
                val currentCategory = iterator.next()
                val c = CategoryInfo.create()

                val map = currentCategory.getValue() as HashMap<*, *>

                c.category = map["category"] as String
                c.image = map["image"] as String
                categoryList.add(c)
            }
        }
        (mView.adapter as MainActivityCategoryAdapter).notifyDataSetChanged()
        Log.i("loadCategoryList","Category Initilized ")
    }

    var mAuthListiner : FirebaseAuth.AuthStateListener = object : FirebaseAuth.AuthStateListener{
        override fun onAuthStateChanged(p0: FirebaseAuth) {
            if(mAuth.currentUser == null){
                startActivity(Intent(this@MainActivity, AuthenticationActivity::class.java))
            }
        }
    }
}
