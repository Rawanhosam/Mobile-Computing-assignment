package com.example.mobileassignment

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class SummaryActivity : AppCompatActivity() {

    private lateinit var db: fitnessDBAbs
    private lateinit var dao: fitnessInterface

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_summary)

        db = fitnessDBAbs.getInstance(this)
        dao = db.fitnessInterface()

        val summaryTextView = findViewById<TextView>(R.id.summaryTextView)
        val date = intent.getStringExtra("date")

        if (date != null) {
            lifecycleScope.launch {
                val activities = dao.getByDate(date)
                val totalDuration = activities.sumOf { it.duration }
                val activityCount = activities.size
                summaryTextView.text = "On $date, you did $activityCount activities for a total of $totalDuration minutes."
            }
        }
    }
}
