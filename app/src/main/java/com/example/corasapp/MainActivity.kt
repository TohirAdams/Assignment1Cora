package com.example.corasapp

import android.R.id.input
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val time = findViewById<TextView>(R.id.inputTime)
        val resButton = findViewById<Button>(R.id.ResButton)
        val suggestion = findViewById<TextView>(R.id.SugText)
        val submit = findViewById<Button>(R.id.SubButton)

        editinputTime.text.toString().trim()

        txtSugText.text = when (input.lowercase()) {
            "morning" -> "Send a Good Morning text to a family member."
                    "Mid-morning" -> "Reach out to a colleague with a quick Thank you."
            "Afternoon" -> "Share a funny meme or interesting link with a friend."
            "Afternoon Snack Time" -> "Send a quick Thank thinking of you message."
            "Dinner" -> "Call a friend or relative for a 5-minute catch up."
            "Night" -> "Leave a thoughtful comment on a friend's post."
            "" -> "Enter the time of day" else ->
                "Only enter valid inputs like 'Morning' or 'Dinner'. "




        }







        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}