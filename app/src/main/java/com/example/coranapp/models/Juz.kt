package com.example.coranapp.models

data class Juz(
    val id: Int,
    val number: Int,
    val startPage: Int,
    val endPage: Int,
    val verseCount: Int
) {
    val displayName: String
        get() = "Juz' $number"

    val pageRange: String
        get() = "$startPage - $endPage"
}