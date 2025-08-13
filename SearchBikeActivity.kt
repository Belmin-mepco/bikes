package com.example.bikeresellerapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.bikeresellerapp.data.AppDatabase
import com.example.bikeresellerapp.databinding.ActivitySearchBikeBinding
import kotlinx.coroutines.launch

class SearchBikeActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySearchBikeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySearchBikeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val db = AppDatabase.getDatabase(this)

        // Handle passed bike number from MainActivity suggestions
        val passedBikeNumber = intent.getStringExtra("bikeNumber")
        if (!passedBikeNumber.isNullOrBlank()) {
            binding.etSearchNumber.setText(passedBikeNumber)
            searchBikeByNumber(passedBikeNumber)
        }

        // Search button click
        binding.btnSearch.setOnClickListener {
            val number = binding.etSearchNumber.text.toString().trim()
            if (number.isEmpty()) {
                Toast.makeText(this, "Enter bike number", Toast.LENGTH_SHORT).show()
            } else {
                searchBikeByNumber(number)
            }
        }


    }

    private fun searchBikeByNumber(number: String) {
        val db = AppDatabase.getDatabase(this)
        lifecycleScope.launch {
            val bike = db.bikeDao().getBikeByNumber(number) // **Only by number**
            runOnUiThread {
                if (bike != null) {
                    binding.tvNumber.text = "Number: ${bike.bikeNumber}"
                    binding.tvModel.text = "Model: ${bike.model}"
                    binding.tvYear.text = "Year: ${bike.year}"
                    binding.tvPrice.text = "Price: ${bike.price}"

                    // Description label stays, content in new line TextView
                    binding.tvDescriptionContent.text = bike.description
                } else {
                    Toast.makeText(this@SearchBikeActivity, "Bike not found", Toast.LENGTH_SHORT).show()
                    clearResults()
                }
            }
        }
    }

    private fun clearResults() {
        binding.tvNumber.text = "Number:"
        binding.tvModel.text = "Model:"
        binding.tvYear.text = "Year:"
        binding.tvPrice.text = "Price:"
        binding.tvDescriptionContent.text = ""
    }
}
