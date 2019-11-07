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
import com.google.firebase.database.*


class MainActivity : AppCompatActivity() {

    private lateinit var database: DatabaseReference
    private var categoryList : MutableList<CategoryInfo> = mutableListOf()
    private lateinit var mView : RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //FirebaseDatabase.getInstance().setPersistenceEnabled(true)
        setContentView(R.layout.activity_main)

        mView = findViewById(R.id.mainRecyclerView)

        database = FirebaseDatabase.getInstance().getReference("/categories")
        database.addValueEventListener(categoryListener)


        //These two arrays are just a test to show the Recycler view in action. Yes the pictures are really crappy looking
        var testCategories = arrayOf("Test Category","Test Second Category","Third Test Category","Fourth Test Category","Fifth Test Category")
        var testImages = arrayOf(R.drawable.baseline_android_black_18dp,
            R.drawable.ic_launcher_background,
            R.drawable.baseline_date_range_black_18dp,
            R.drawable.baseline_bookmark_black_18dp,
            R.drawable.baseline_fingerprint_black_18dp)

        mView.layoutManager = LinearLayoutManager(this)
        mView.adapter = MainActivityCategoryAdapter(categoryList,testImages)
        //ArrayAdapter(this,R.layout.category_list_item,categoryList)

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
        }
        Log.d("onOptionsItemSelected","intent "+item.itemId+" starting")
        startActivity(intent)
        return true
    }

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

                val map = currentCategory.getValue() as HashMap<String,String>

                c.category = map["category"] as String
                c.image = map["image"] as String
                categoryList.add(c)

                Log.i("loadCategoryList","Category: "+c.category  )
            }
        }
        (mView.adapter as MainActivityCategoryAdapter).notifyDataSetChanged()
    }

    var categoryListener: ValueEventListener = object : ValueEventListener {
        override fun onDataChange(dataSnapshot: DataSnapshot) {
            Log.i("categoryListener","categories initilized")
            loadCategoryList(dataSnapshot)
        }
        override fun onCancelled(databaseError: DatabaseError) {
            Toast.makeText(null,"An Error Occured Try Again Later",Toast.LENGTH_LONG).show()
            // Getting Item failed, log a message
            Log.w("categoryListener", "loadItem:onCancelled", databaseError.toException())
        }
    }
}
