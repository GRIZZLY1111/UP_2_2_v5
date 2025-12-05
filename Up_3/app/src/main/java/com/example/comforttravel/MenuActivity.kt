package com.example.comforttravel

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageButton

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        findViewById<ImageButton>(R.id.next).setOnClickListener {
            startActivity(Intent(this, AddTravelActivity::class.java))
        }

        findViewById<ImageButton>(R.id.nexttwo).setOnClickListener {
            startActivity(Intent(this, TravelListActivity::class.java))
        }
    }
}