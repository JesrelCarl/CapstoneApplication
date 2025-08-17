package com.example.greencycle

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CommunityActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_community)

        val btnDiscussions = findViewById<TextView>(R.id.btnDiscussions)
        val btnReport = findViewById<TextView>(R.id.btnReport)

        btnDiscussions.setOnClickListener {
            val intent = Intent(this, DiscussionActivity::class.java)
            startActivity(intent)
        }

        btnReport.setOnClickListener {
            val intent = Intent(this, ReportActivity::class.java)
            startActivity(intent)
        }
    }
}

