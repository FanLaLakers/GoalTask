package com.example.goaltask

import GoalViewModel
import android.graphics.Color
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.lifecycle.Observer

class MainActivity : AppCompatActivity() {

    private val viewModel: GoalViewModel by viewModels()

    private lateinit var goalEditText: EditText
    private lateinit var dateEditText: EditText
    private lateinit var timeEditText: EditText
    private lateinit var saveButton: Button
    private lateinit var displayTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        goalEditText = findViewById(R.id.goalEditText)
        dateEditText = findViewById(R.id.dateEditText)
        timeEditText = findViewById(R.id.timeEditText)
        saveButton = findViewById(R.id.saveButton)
        displayTextView = findViewById(R.id.displayTextView)


        viewModel.loadData()


        viewModel.goalDataLiveData.observe(this, Observer { data ->
            goalEditText.setText(data.goal)
            dateEditText.setText(data.date)
            timeEditText.setText(data.time)


            val isExpired = viewModel.isTimeExpired(data.date, data.time)
            val displayText = "Цель: ${data.goal}\nДата: ${data.date}\nВремя: ${data.time}"

            displayTextView.text = displayText

            if (isExpired) {
                displayTextView.setTextColor(Color.RED)
            } else {
                displayTextView.setTextColor(Color.BLACK)
            }
        })


        saveButton.setOnClickListener {
            val goal = goalEditText.text.toString()
            val date = dateEditText.text.toString()
            val time = timeEditText.text.toString()


            if (goal.isNotBlank() && date.isNotBlank() && time.isNotBlank()) {
                viewModel.saveData(goal, date, time)
            }
        }
    }
}