package com.example.bikeresellerapp

data class BikeFirestore(
    var id: String = "",
    var bikeNumber: String = "",
    var model: String = "",
    var year: Int = 0,
    var price: Int = 0,
    var description: String = "" // NEW FIELD
)
