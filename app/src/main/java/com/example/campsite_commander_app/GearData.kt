package com.example.campsite_commander_app

// Parallel arrays holding pre-loaded sample gear data
object GearData {

    val itemNames = mutableListOf(
        "Tent",
        "Marshmallows",
        "Flashlight",
        "Sleeping Bag",
        "First Aid Kit"
    )

    val itemCategories = mutableListOf(
        "Shelter",
        "Food",
        "Safety",
        "Shelter",
        "First Aid"
    )

    // Parallel quantities array , indices match itemNames
    val itemQuantities = mutableListOf(1, 3, 2, 1, 1)

    val itemComments = mutableListOf(
        "4-person waterproof",
        "For S'mores (Mega size)",
        "Check batteries (AA)",
        "",
        "Check expiry date"
    )
}