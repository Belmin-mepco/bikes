package com.example.bikeresellerapp

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.inputmethod.InputMethodManager
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.bikeresellerapp.data.AppDatabase
import com.example.bikeresellerapp.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase.getDatabase(this)

        // Add Bike button
        binding.btnAdd.setOnClickListener {
            startActivity(Intent(this, AddBikeActivity::class.java))
        }

        // All Bikes button
        binding.btnAllBikes.setOnClickListener {
            startActivity(Intent(this, AllBikesActivity::class.java))
        }

        // Force focus and show keyboard when app launches
        binding.searchView.requestFocus()
        binding.searchView.postDelayed({
            val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
            imm.showSoftInput(binding.searchView, InputMethodManager.SHOW_FORCED)
        }, 200)

        // Only search by bike number
        binding.searchView.threshold = 1
        binding.searchView.setOnItemClickListener { _, _, position, _ ->
            val selected = binding.searchView.adapter.getItem(position) as String
            openSearchResult(selected)
        }

        // Live auto-complete suggestions by number
        binding.searchView.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s?.toString() ?: ""
                if (query.isNotEmpty()) {
                    lifecycleScope.launch {
                        val results = db.bikeDao().searchBikesByPartialNumber(query)
                        val suggestions = results.map { it.bikeNumber }
                        runOnUiThread {
                            val adapter = ArrayAdapter(
                                this@MainActivity,
                                android.R.layout.simple_dropdown_item_1line,
                                suggestions
                            )
                            binding.searchView.setAdapter(adapter)
                            binding.searchView.showDropDown()
                        }
                    }
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Manual search button (by number)
        binding.btnSearch.setOnClickListener {
            val query = binding.searchView.text.toString().trim()
            if (query.isEmpty()) {
                Toast.makeText(this, "Enter bike number", Toast.LENGTH_SHORT).show()
            } else {
                openSearchResult(query)
            }
        }
    }

    private fun openSearchResult(bikeNumber: String) {
        val intent = Intent(this, SearchBikeActivity::class.java)
        intent.putExtra("bikeNumber", bikeNumber)
        startActivity(intent)
    }
}
