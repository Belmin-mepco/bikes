package com.example.bikeresellerapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bikeresellerapp.databinding.ActivityAddBikeBinding
import com.google.firebase.firestore.FirebaseFirestore

class AddBikeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddBikeBinding
    private val firestore = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddBikeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSave.setOnClickListener {
            saveBikeToFirestore()
        }
    }

    private fun saveBikeToFirestore() {
        val bikeNumber = binding.etBikeNumber.text.toString().trim()
        val model = binding.etModel.text.toString().trim()
        val yearString = binding.etYear.text.toString().trim()
        val priceString = binding.etPrice.text.toString().trim()
        val description = binding.etDescription.text.toString().trim()

        if (bikeNumber.isEmpty() || model.isEmpty() || yearString.isEmpty()
            || priceString.isEmpty() || description.isEmpty()
        ) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val year = yearString.toIntOrNull()
        val price = priceString.toIntOrNull()


        if (year == null || price == null) {
            Toast.makeText(this, "Year and Price must be numbers", Toast.LENGTH_SHORT).show()
            return
        }

        val newBike = BikeFirestore(
            bikeNumber = bikeNumber,
            model = model,
            year = year,
            price = price,
            description = description
        )

        firestore.collection("bikes")
            .add(newBike)
            .addOnSuccessListener {
                Toast.makeText(this, "Bike saved with description ✅", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Failed: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }
}
