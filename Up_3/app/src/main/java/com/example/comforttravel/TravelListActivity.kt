package com.example.comforttravel

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.ImageButton
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TravelListActivity : AppCompatActivity() {
    private lateinit var db: TravelDatabase
    private lateinit var adapter: TravelAdapter
    private val mainHandler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_travel_list)

        db = TravelDatabase.getDatabase(this)
        adapter = TravelAdapter { travel ->
            Thread {
                db.travelDao().delete(travel)
                refreshList()
            }.start()
        }

        findViewById<RecyclerView>(R.id.recycler_travels).apply {
            this.adapter = this@TravelListActivity.adapter
            layoutManager = LinearLayoutManager(this@TravelListActivity)
        }

        findViewById<ImageButton>(R.id.btn_back).setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        refreshList()
    }

    private fun refreshList() {
        Thread {
            val list = db.travelDao().getAllTravels()
            mainHandler.post {
                adapter.submitList(list)
            }
        }.start()
    }
}