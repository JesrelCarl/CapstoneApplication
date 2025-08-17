package com.example.greencycle

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ReportActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_report)


        val reportMessage = findViewById<EditText>(R.id.reportMessage)
        val submitButton = findViewById<Button>(R.id.submitReportButton)


        submitButton.setOnClickListener {
            val message = reportMessage.text.toString().trim()

            if (message.isNotEmpty()) {

                Toast.makeText(this, "Report submitted: $message", Toast.LENGTH_LONG).show()
                reportMessage.text.clear()
            } else {
                Toast.makeText(this, "Please enter a description of the issue.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}


