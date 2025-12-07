package com.example.comforttravel

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.DatePicker
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import java.util.Calendar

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
        val datePicker = findViewById<DatePicker>(R.id.datePicker)

        val calendar = Calendar.getInstance()
        datePicker.init(
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH),
            null
        )

        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val dest = etDest.text.toString().trim()

            if (title.isEmpty() || dest.isEmpty()) {
                Toast.makeText(this, R.string.fill_all_fields, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val year = datePicker.year
            val month = datePicker.month + 1
            val day = datePicker.dayOfMonth
            val formattedDate = String.format("%04d-%02d-%02d", year, month, day)

            Thread {
                db.travelDao().insert(Travel(title = title, destination = dest, startDate = formattedDate))
                runOnUiThread {
                    Toast.makeText(this@AddTravelActivity, R.string.travel_saved, Toast.LENGTH_SHORT).show()
                    finish()
                }
            }.start()
        }
    }
}