package com.example.coranapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.coranapp.data.QuranDataSource
import com.example.coranapp.databinding.ActivitySourateDetailBinding
import com.example.coranapp.models.Sourate

class SourateDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySourateDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySourateDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val sourate = intent.getSerializableExtra("SOURATE_EXTRA") as? Sourate
        sourate?.let {
            binding.sourateName.text = it.name
            binding.sourateNameArabic.text = it.nameArabic
            binding.sourateDetails.text = "${it.type} - ${it.verseCount} versets"

            // Charger le texte de la sourate
            val sourateText = QuranDataSource.getSourateText(it.id)
            binding.sourateText.text = sourateText
        }
    }
}