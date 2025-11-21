package com.example.mobileassignment

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var db: fitnessDBAbs
    private lateinit var dao: fitnessInterface
    private var currentData: List<FitnessDB> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = fitnessDBAbs.getInstance(this)
        dao = db.fitnessInterface()

        val etName = findViewById<EditText>(R.id.editTextText)
        val etDuration = findViewById<EditText>(R.id.editTextText2)
        val datePicker = findViewById<DatePicker>(R.id.calendarView)
        val btnAdd = findViewById<Button>(R.id.button)
        val btnFilter = findViewById<Button>(R.id.button2)
        val btnAll = findViewById<Button>(R.id.button3)
        val listView = findViewById<ListView>(R.id.listView)

        fun getSelectedDate(): String {
            val day = datePicker.dayOfMonth
            val month = datePicker.month + 1 // Month is 0-based
            val year = datePicker.year
            return "$day/$month/$year"
        }

        // SAVE BUTTON
        btnAdd.setOnClickListener {
            val name = etName.text.toString()
            val duration = etDuration.text.toString().toIntOrNull()
            val date = getSelectedDate()

            if (name.isEmpty() || duration == null) {
                Toast.makeText(this, "Please enter valid data", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val activity = FitnessDB(activityName = name, duration = duration, date = date)

            lifecycleScope.launch {
                dao.insert(activity)
                Toast.makeText(this@MainActivity, "Saved!", Toast.LENGTH_SHORT).show()
                loadAll(listView)
            }
        }

        // FILTER BUTTON
        btnFilter.setOnClickListener {
            val selectedDate = getSelectedDate()
            lifecycleScope.launch {
                val list = dao.getByDate(selectedDate)
                updateList(listView, list)
            }
        }

        // SHOW ALL BUTTON
        btnAll.setOnClickListener {
            lifecycleScope.launch {
                loadAll(listView)
            }
        }

        // Load at start
        lifecycleScope.launch {
            loadAll(listView)
        }

        // CLICK LIST ITEM TO OPEN SUMMARY
        listView.setOnItemClickListener { _, _, position, _ ->
            val item = currentData[position]

            val intent = Intent(this, SummaryActivity::class.java)
            intent.putExtra("date", item.date)
            startActivity(intent)
        }
    }

    private suspend fun loadAll(listView: ListView) {
        val list = dao.getAll()
        updateList(listView, list)
    }

    private fun updateList(listView: ListView, data: List<FitnessDB>) {
        currentData = data
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            data.map { "${it.activityName} - ${it.duration} min - ${it.date}" }
        )
        listView.adapter = adapter
    }
}
