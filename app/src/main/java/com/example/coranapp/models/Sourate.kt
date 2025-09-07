package com.example.coranapp.models

data class Sourate(
    val id: Int,
    val name: String,
    val nameArabic: String,
    val type: String, // Makki or Madani
    val verseCount: Int,
    val revelationOrder: Int,
    var isFavorite: Boolean = false
)