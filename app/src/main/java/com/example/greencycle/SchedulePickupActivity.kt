package com.example.greencycle

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class SchedulePickupActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.schedule_pickup)

        val backArrow: ImageView = findViewById(R.id.backArrow)
        val subscribeBtn1: Button = findViewById(R.id.subscribeBtn1)
        val subscribeBtn2: Button = findViewById(R.id.subscribeBtn2)

        backArrow.setOnClickListener {
            // Go back to MainActivity
            finish()
        }

        subscribeBtn1.setOnClickListener {
            val intent = Intent(this, SchedulePickupPaymentActivity::class.java)
            startActivity(intent)
        }

        subscribeBtn2.setOnClickListener {
            val intent = Intent(this, SchedulePickupRegularActivity::class.java)
            startActivity(intent)
        }
    }
}

