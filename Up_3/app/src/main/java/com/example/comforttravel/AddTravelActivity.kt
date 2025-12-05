package com.example.comforttravel

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
class AddTravelActivity : AppCompatActivity() {
    private lateinit var db: TravelDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_travel)

        db = TravelDatabase.getDatabase(this)

        val btnBack = findViewById<ImageButton>(R.id.btn_back)
        val btnSave = findViewById<Button>(R.id.btn_save)
        val etTitle = findViewById<EditText>(R.id.et_title)
        val etDest = findViewById<EditText>(R.id.et_destination)
        val etDate = findViewById<EditText>(R.id.et_date)

        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val dest = etDest.text.toString().trim()
            val date = etDate.text.toString().trim()

            if (title.isEmpty() || dest.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, R.string.fill_all_fields, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Thread {
                db.travelDao().insert(Travel(title = title, destination = dest, startDate = date))
                runOnUiThread {
                    Toast.makeText(this@AddTravelActivity, R.string.travel_saved, Toast.LENGTH_SHORT).show()
                    finish()
                }
            }.start()
        }
    }
}