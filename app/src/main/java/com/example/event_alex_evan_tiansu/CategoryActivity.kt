package com.example.event_alex_evan_tiansu

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CategoryActivity : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)
        val categoryClicked = intent.extras!!.getString("category")
        Toast.makeText(this,categoryClicked,Toast.LENGTH_SHORT).show()
    }
}