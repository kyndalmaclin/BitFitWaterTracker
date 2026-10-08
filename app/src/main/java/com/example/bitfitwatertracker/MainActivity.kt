
package com.example.bitfitwatertracker

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var database: WaterDatabase
    private lateinit var adapter: WaterAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val glassesInput =
            findViewById<EditText>(R.id.glassesInput)

        val saveButton =
            findViewById<Button>(R.id.saveButton)

        val recyclerView =
            findViewById<RecyclerView>(R.id.waterRecyclerView)

        database = WaterDatabase.getDatabase(this)

        adapter = WaterAdapter(emptyList())

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Automatically display saved entries
        database.waterEntryDao()
            .getAllEntries()
            .observe(this) { entries ->
                adapter.updateEntries(entries)
            }

        // Save a new water entry
        saveButton.setOnClickListener {

            val glasses =
                glassesInput.text.toString().toIntOrNull()

            if (glasses == null || glasses <= 0) {
                Toast.makeText(
                    this,
                    "Please enter a valid number",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val date = SimpleDateFormat(
                "MMM dd, yyyy",
                Locale.getDefault()
            ).format(Date())

            val entry = WaterEntry(
                glasses = glasses,
                date = date
            )

            lifecycleScope.launch {
                withContext(Dispatchers.IO) {
                    database.waterEntryDao().insert(entry)
                }

                glassesInput.text.clear()

                Toast.makeText(
                    this@MainActivity,
                    "Water entry saved!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}
