package com.example.coranapp.data

import com.example.coranapp.models.Juz
import com.example.coranapp.models.Sourate

object QuranDataSource {
    fun getSourates(): List<Sourate> {
        return listOf(
            Sourate(1, "AL-FĀTIHAH", "الفاتحة", "Makki", 7, 5),
            Sourate(2, "AL-BAQARAH", "البقرة", "Madani", 286, 87),
            Sourate(3, "ĀL-'IMRĀN", "آل عمران", "Madani", 200, 89),
            Sourate(4, "AN-NISĀ'", "النساء", "Madani", 176, 92),
            Sourate(5, "AL-MĀ'-IDAH", "المائدة", "Madani", 120, 112),
            // Ajoutez toutes les sourates ici...
        )
    }

    fun getJuzList(): List<Juz> {
        return listOf(
            Juz(1, 1, 1, 22, 148),
            Juz(2, 2, 22, 42, 111),
            Juz(3, 3, 42, 62, 126),
            Juz(4, 4, 62, 82, 132),
            Juz(5, 5, 82, 102, 124),
            // Ajoutez tous les juz' ici...
        )
    }

    // Fonction pour obtenir le texte d'une sourate
    fun getSourateText(sourateId: Int): String {
        // Implémentez cette fonction pour retourner le texte de la sourate
        // Pour l'instant, on retourne un texte factice
        return when (sourateId) {
            1 -> "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ (1) الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ (2) الرَّحْمَٰنِ الرَّحِيمِ (3) مَالِكِ يَوْمِ الدِّينِ (4) إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ (5) اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ (6) صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ (7)"
            else -> "Texte de la sourate non disponible."
        }
    }
}