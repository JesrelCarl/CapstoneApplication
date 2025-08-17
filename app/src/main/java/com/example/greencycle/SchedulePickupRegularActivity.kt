package com.example.greencycle

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class SchedulePickupRegularActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.schedule_pickup_regular)

        val backArrow: ImageView = findViewById(R.id.backArrow)

        backArrow.setOnClickListener {
            finish() // Return to SchedulePickupActivity
        }
    }
}
