package com.example.socialsparksapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val timeInput = findViewById<EditText>(R.id.timeInput)
        val sparkButton = findViewById<Button>(R.id.sparkButton)
        val resultText = findViewById<TextView>(R.id.resultText)
        val resetButton = findViewById<Button>(R.id.resetButton)

        sparkButton.setOnClickListener {
            val time = timeInput.text.toString().trim().lowercase()

            if (time == "morning") {
                resultText.text = "Share a positive quote to start the day! ☀️"
            } else if (time == "afternoon") {
                resultText.text = "Post a photo of your lunch or a quick tip! 🍱"
            } else if (time == "evening") {
                resultText.text = "Ask your followers about their day's highlight! 🌙"
            } else if (time == "") {
                resultText.text = "Please enter a time first!"
            } else {
                resultText.text = "Try: Morning, Afternoon, or Evening."
            }
        }

        resetButton.setOnClickListener {
            timeInput.text.clear()
            resultText.text = "Your spark will appear here"
        }
    }
}