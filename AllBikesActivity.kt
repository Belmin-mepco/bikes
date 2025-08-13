package com.example.bikeresellerapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bikeresellerapp.databinding.ActivityAllBikesBinding
import com.google.firebase.firestore.FirebaseFirestore

class AllBikesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAllBikesBinding
    private lateinit var bikeAdapter: BikeListAdapter
    private val firestore = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAllBikesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup RecyclerView
        bikeAdapter = BikeListAdapter(
            onDeleteClicked = { bike -> deleteBike(bike.id) },
            onEditClicked = { bike ->
                Toast.makeText(this, "Edit clicked for ${bike.bikeNumber}", Toast.LENGTH_SHORT).show()
            }
        )

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@AllBikesActivity)
            adapter = bikeAdapter
        }

        // Start listening to Firestore data
        listenForBikes()
    }

    private fun listenForBikes() {
        firestore.collection("bikes")
            .addSnapshotListener { snapshots, e ->
                if (e != null) {
                    Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                    return@addSnapshotListener
                }

                val bikesList = snapshots?.documents?.mapNotNull { doc ->
                    doc.toObject(BikeFirestore::class.java)?.copy(id = doc.id)
                } ?: emptyList()

                bikeAdapter.submitList(bikesList)
            }
    }

    private fun deleteBike(bikeId: String) {
        firestore.collection("bikes").document(bikeId).delete()
            .addOnSuccessListener {
                Toast.makeText(this, "Bike deleted", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Delete failed: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }
}
