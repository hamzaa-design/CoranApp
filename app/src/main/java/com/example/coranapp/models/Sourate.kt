package com.example.coranapp.models

import java.io.Serializable

data class Sourate(
    val id: Int,
    val name: String,
    val nameArabic: String,
    val type: String,
    val verseCount: Int,
    val revelationOrder: Int,
    var isFavorite: Boolean = false
) : Serializable