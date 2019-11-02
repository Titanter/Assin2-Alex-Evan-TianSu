package com.example.event_alex_evan_tiansu

import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    /**
     * This method sets up the option menu refrencing the menu
     * xml file created
     */
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        super.onCreateOptionsMenu(menu)
        menuInflater.inflate(R.menu.main,menu)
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
        startActivity(intent)
        return true
    }
}
